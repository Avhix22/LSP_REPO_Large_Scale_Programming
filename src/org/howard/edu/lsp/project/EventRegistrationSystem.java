package org.howard.edu.lsp.project;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.howard.edu.lsp.project.exception.AttendeeNotFoundException;
import org.howard.edu.lsp.project.exception.DuplicateAttendeeException;
import org.howard.edu.lsp.project.exception.DuplicateEventException;
import org.howard.edu.lsp.project.exception.DuplicateRegistrationException;
import org.howard.edu.lsp.project.exception.EventCapacityExceededException;
import org.howard.edu.lsp.project.exception.EventNotFoundException;
import org.howard.edu.lsp.project.exception.EventNotOpenException;
import org.howard.edu.lsp.project.exception.InvalidEventStateException;
import org.howard.edu.lsp.project.exception.InvalidEventUpdateException;
import org.howard.edu.lsp.project.exception.InvalidRegistrationStateException;
import org.howard.edu.lsp.project.exception.RegistrationNotFoundException;

/**
 * The Howard University Event Registration System: the single entry point for
 * managing events, attendees and registrations.
 *
 * <p>The system keeps every event, attendee and registration, looks them up by
 * identifier, and enforces the rules that span more than one object, such as
 * unique identifiers. Rules that belong to a single event (status, capacity,
 * duplicate registrations) are enforced by {@link Event} itself. Every rule
 * violation is reported with a subclass of
 * {@link org.howard.edu.lsp.project.exception.EventRegistrationException}.</p>
 *
 * <p>Data is held in memory. Results are returned in the order items were
 * created.</p>
 */
public class EventRegistrationSystem {

    /** Prefix of every generated registration identifier, e.g. {@code REG-1}. */
    private static final String REGISTRATION_ID_PREFIX = "REG-";

    /** All events, keyed by event identifier, in creation order. */
    private final Map<String, Event> events = new LinkedHashMap<>();
    /** All attendees, keyed by attendee identifier, in creation order. */
    private final Map<String, Attendee> attendees = new LinkedHashMap<>();
    /** All registrations, keyed by registration identifier, in creation order. */
    private final Map<String, Registration> registrations = new LinkedHashMap<>();
    /** Source of the current date and time. */
    private final Clock clock;
    /** How many registrations have been created; used to number new ones. */
    private int registrationsCreated;

    /**
     * Creates an empty system that uses the computer's clock and time zone.
     */
    public EventRegistrationSystem() {
        this(Clock.systemDefaultZone());
    }

    /**
     * Creates an empty system that reads the current time from the given
     * clock. Tests pass a fixed clock so dates are predictable.
     *
     * @param clock the clock used for registration timestamps and for checking
     *        whether an event's date has been reached
     * @throws IllegalArgumentException if the clock is null
     */
    public EventRegistrationSystem(Clock clock) {
        this.clock = Validation.requireNonNull(clock, "clock");
    }

    /**
     * Returns the current date and time according to the system's clock.
     *
     * @return the current date and time
     */
    private LocalDateTime now() {
        return LocalDateTime.now(clock);
    }

    // ----- Events -----

    /**
     * Creates a new OPEN event.
     *
     * @param eventId the unique event identifier
     * @param name the event name
     * @param description the event description
     * @param location where the event takes place
     * @param dateTime when the event takes place
     * @param maxCapacity the maximum number of attendees; must be at least 1
     * @return the new event
     * @throws DuplicateEventException if another event already uses the identifier
     * @throws IllegalArgumentException if any value is null or blank, or the
     *         capacity is less than 1
     */
    public Event createEvent(String eventId, String name, String description, String location,
            LocalDateTime dateTime, int maxCapacity) {
        Event event = new Event(eventId, name, description, location, dateTime, maxCapacity);
        if (events.containsKey(event.getEventId())) {
            throw new DuplicateEventException("An event with identifier " + event.getEventId() + " already exists");
        }
        events.put(event.getEventId(), event);
        return event;
    }

    /**
     * Retrieves an event by identifier.
     *
     * @param eventId the event identifier
     * @return the event
     * @throws EventNotFoundException if no event has the identifier
     */
    public Event getEvent(String eventId) {
        Event event = eventId == null ? null : events.get(eventId.trim());
        if (event == null) {
            throw new EventNotFoundException("No event exists with identifier " + eventId);
        }
        return event;
    }

    /**
     * Returns every event in the order they were created.
     *
     * @return an unmodifiable list of all events
     */
    public List<Event> getAllEvents() {
        return Collections.unmodifiableList(new ArrayList<>(events.values()));
    }

    /**
     * Modifies an event's information. Allowed only before the event's date
     * and only while the event is not canceled.
     *
     * @param eventId the identifier of the event to modify
     * @param name the new name
     * @param description the new description
     * @param location the new location
     * @param dateTime the new date and time; must not be in the past
     * @param maxCapacity the new capacity; must be at least 1 and no lower than
     *        the number of attendees already registered
     * @return the updated event
     * @throws EventNotFoundException if no event has the identifier
     * @throws InvalidEventUpdateException if the event is canceled, its date
     *         has been reached, the new date is in the past, or the new
     *         capacity is below the number of registered attendees
     * @throws IllegalArgumentException if any value is null or blank, or the
     *         capacity is less than 1
     */
    public Event updateEvent(String eventId, String name, String description, String location,
            LocalDateTime dateTime, int maxCapacity) {
        Event event = getEvent(eventId);
        event.update(name, description, location, dateTime, maxCapacity, now());
        return event;
    }

    /**
     * Closes an event so it accepts no more registrations.
     *
     * @param eventId the identifier of the event to close
     * @return the closed event
     * @throws EventNotFoundException if no event has the identifier
     * @throws InvalidEventStateException if the event is not OPEN
     */
    public Event closeEvent(String eventId) {
        Event event = getEvent(eventId);
        event.close();
        return event;
    }

    /**
     * Cancels an event. A canceled event accepts no registrations and can no
     * longer be modified.
     *
     * @param eventId the identifier of the event to cancel
     * @return the canceled event
     * @throws EventNotFoundException if no event has the identifier
     * @throws InvalidEventStateException if the event is already canceled
     */
    public Event cancelEvent(String eventId) {
        Event event = getEvent(eventId);
        event.cancel();
        return event;
    }

    // ----- Attendees -----

    /**
     * Creates a new attendee record.
     *
     * @param attendeeId the unique attendee identifier
     * @param firstName the attendee's first name
     * @param lastName the attendee's last name
     * @param email the attendee's email address
     * @return the new attendee
     * @throws DuplicateAttendeeException if another attendee already uses the identifier
     * @throws IllegalArgumentException if any value is null or blank, or the
     *         email address is malformed
     */
    public Attendee createAttendee(String attendeeId, String firstName, String lastName, String email) {
        Attendee attendee = new Attendee(attendeeId, firstName, lastName, email);
        if (attendees.containsKey(attendee.getAttendeeId())) {
            throw new DuplicateAttendeeException(
                    "An attendee with identifier " + attendee.getAttendeeId() + " already exists");
        }
        attendees.put(attendee.getAttendeeId(), attendee);
        return attendee;
    }

    /**
     * Retrieves an attendee by identifier.
     *
     * @param attendeeId the attendee identifier
     * @return the attendee
     * @throws AttendeeNotFoundException if no attendee has the identifier
     */
    public Attendee getAttendee(String attendeeId) {
        Attendee attendee = attendeeId == null ? null : attendees.get(attendeeId.trim());
        if (attendee == null) {
            throw new AttendeeNotFoundException("No attendee exists with identifier " + attendeeId);
        }
        return attendee;
    }

    /**
     * Returns every attendee in the order they were created.
     *
     * @return an unmodifiable list of all attendees
     */
    public List<Attendee> getAllAttendees() {
        return Collections.unmodifiableList(new ArrayList<>(attendees.values()));
    }

    // ----- Registrations -----

    /**
     * Registers an attendee for an event. Succeeds only when the attendee
     * exists, the event exists, the event is OPEN, the event is not full, and
     * the attendee is not already registered for it.
     *
     * @param attendeeId the identifier of the attendee who is registering
     * @param eventId the identifier of the event
     * @return the new ACTIVE registration
     * @throws AttendeeNotFoundException if no attendee has the identifier
     * @throws EventNotFoundException if no event has the identifier
     * @throws EventNotOpenException if the event is CLOSED or CANCELED
     * @throws DuplicateRegistrationException if the attendee is already registered
     * @throws EventCapacityExceededException if the event is full
     */
    public Registration registerAttendee(String attendeeId, String eventId) {
        Attendee attendee = getAttendee(attendeeId);
        Event event = getEvent(eventId);
        String registrationId = REGISTRATION_ID_PREFIX + (registrationsCreated + 1);
        Registration registration = event.register(attendee, registrationId, now());
        registrationsCreated++;
        registrations.put(registrationId, registration);
        return registration;
    }

    /**
     * Retrieves a registration by identifier.
     *
     * @param registrationId the registration identifier
     * @return the registration
     * @throws RegistrationNotFoundException if no registration has the identifier
     */
    public Registration getRegistration(String registrationId) {
        Registration registration = registrationId == null ? null : registrations.get(registrationId.trim());
        if (registration == null) {
            throw new RegistrationNotFoundException("No registration exists with identifier " + registrationId);
        }
        return registration;
    }

    /**
     * Cancels a registration, which makes its seat available again.
     *
     * @param registrationId the identifier of the registration to cancel
     * @return the canceled registration
     * @throws RegistrationNotFoundException if no registration has the identifier
     * @throws InvalidRegistrationStateException if it is already canceled
     */
    public Registration cancelRegistration(String registrationId) {
        Registration registration = getRegistration(registrationId);
        registration.cancel();
        return registration;
    }

    // ----- Queries -----

    /**
     * Lists the attendees registered for an event, in the order they
     * registered. Canceled registrations are not included.
     *
     * @param eventId the event identifier
     * @return an unmodifiable list of registered attendees
     * @throws EventNotFoundException if no event has the identifier
     */
    public List<Attendee> getAttendeesForEvent(String eventId) {
        return getEvent(eventId).getRegisteredAttendees();
    }

    /**
     * Lists the events an attendee is registered for, in the order the
     * registrations were made. Canceled registrations are not included.
     *
     * @param attendeeId the attendee identifier
     * @return an unmodifiable list of events
     * @throws AttendeeNotFoundException if no attendee has the identifier
     */
    public List<Event> getEventsForAttendee(String attendeeId) {
        Attendee attendee = getAttendee(attendeeId);
        List<Event> result = new ArrayList<>();
        for (Registration registration : registrations.values()) {
            if (registration.isActive() && registration.getAttendee().equals(attendee)) {
                result.add(registration.getEvent());
            }
        }
        return Collections.unmodifiableList(result);
    }
}
