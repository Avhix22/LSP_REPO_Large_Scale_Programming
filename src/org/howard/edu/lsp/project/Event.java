package org.howard.edu.lsp.project;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import org.howard.edu.lsp.project.exception.DuplicateRegistrationException;
import org.howard.edu.lsp.project.exception.EventCapacityExceededException;
import org.howard.edu.lsp.project.exception.EventNotOpenException;
import org.howard.edu.lsp.project.exception.InvalidEventStateException;
import org.howard.edu.lsp.project.exception.InvalidEventUpdateException;

/**
 * A university-sponsored activity that attendees may register to attend.
 *
 * <p>An event knows its own details, its status and its registrations, and it
 * enforces the rules that depend only on itself: only an OPEN event accepts
 * registrations, the maximum capacity is never exceeded, and an attendee holds
 * at most one active registration. Anyone may read an event, but only classes
 * in this package (in practice {@link EventRegistrationSystem}) can change it,
 * so those rules cannot be bypassed. Two events are equal when they have the
 * same identifier.</p>
 */
public final class Event {

    /** The unique event identifier; never changes. */
    private final String eventId;
    /** The event name. */
    private String name;
    /** What the event is about. */
    private String description;
    /** Where the event takes place. */
    private String location;
    /** When the event takes place. */
    private LocalDateTime dateTime;
    /** The most attendees that may hold active registrations at once. */
    private int maxCapacity;
    /** Whether the event is OPEN, CLOSED or CANCELED. */
    private EventStatus status;
    /** Every registration made for this event, active and canceled, oldest first. */
    private final List<Registration> registrations = new ArrayList<>();

    /**
     * Creates an OPEN event with no registrations.
     *
     * @param eventId the unique event identifier
     * @param name the event name
     * @param description the event description
     * @param location where the event takes place
     * @param dateTime when the event takes place
     * @param maxCapacity the maximum number of attendees; must be at least 1
     * @throws IllegalArgumentException if any value is null or blank, or the
     *         capacity is less than 1
     */
    public Event(String eventId, String name, String description, String location,
            LocalDateTime dateTime, int maxCapacity) {
        this.eventId = Validation.requireText(eventId, "eventId");
        this.name = Validation.requireText(name, "name");
        this.description = Validation.requireText(description, "description");
        this.location = Validation.requireText(location, "location");
        this.dateTime = Validation.requireNonNull(dateTime, "dateTime");
        this.maxCapacity = validateCapacity(maxCapacity);
        this.status = EventStatus.OPEN;
    }

    /**
     * Checks that a capacity is at least 1.
     *
     * @param capacity the capacity to check
     * @return the same capacity
     * @throws IllegalArgumentException if the capacity is less than 1
     */
    private static int validateCapacity(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("maxCapacity must be at least 1, was " + capacity);
        }
        return capacity;
    }

    /**
     * Returns the unique event identifier.
     *
     * @return the event identifier
     */
    public String getEventId() {
        return eventId;
    }

    /**
     * Returns the event name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the event description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns where the event takes place.
     *
     * @return the location
     */
    public String getLocation() {
        return location;
    }

    /**
     * Returns when the event takes place.
     *
     * @return the event date and time
     */
    public LocalDateTime getDateTime() {
        return dateTime;
    }

    /**
     * Returns the maximum number of attendees.
     *
     * @return the maximum capacity
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }

    /**
     * Returns the current event status.
     *
     * @return OPEN, CLOSED or CANCELED
     */
    public EventStatus getStatus() {
        return status;
    }

    /**
     * Tells whether the event currently accepts registrations.
     *
     * @return true if the status is OPEN
     */
    public boolean isOpen() {
        return status == EventStatus.OPEN;
    }

    /**
     * Returns the number of active registrations, that is, seats taken.
     *
     * @return the number of active registrations
     */
    public int getActiveRegistrationCount() {
        int count = 0;
        for (Registration registration : registrations) {
            if (registration.isActive()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the number of seats still available.
     *
     * @return the maximum capacity minus the active registrations
     */
    public int getAvailableSeats() {
        return maxCapacity - getActiveRegistrationCount();
    }

    /**
     * Tells whether every seat is taken.
     *
     * @return true if there are no available seats
     */
    public boolean isFull() {
        return getAvailableSeats() == 0;
    }

    /**
     * Tells whether an attendee holds an active registration for this event.
     *
     * @param attendee the attendee to look for
     * @return true if the attendee has an active registration
     */
    public boolean hasActiveRegistrationFor(Attendee attendee) {
        return findActiveRegistration(attendee) != null;
    }

    /**
     * Returns every registration ever made for this event, active and
     * canceled, in the order they were made.
     *
     * @return an unmodifiable list of registrations
     */
    public List<Registration> getRegistrations() {
        return Collections.unmodifiableList(new ArrayList<>(registrations));
    }

    /**
     * Returns the attendees holding active registrations, in the order they
     * registered.
     *
     * @return an unmodifiable list of registered attendees
     */
    public List<Attendee> getRegisteredAttendees() {
        List<Attendee> attendees = new ArrayList<>();
        for (Registration registration : registrations) {
            if (registration.isActive()) {
                attendees.add(registration.getAttendee());
            }
        }
        return Collections.unmodifiableList(attendees);
    }

    /**
     * Finds the attendee's active registration for this event.
     *
     * @param attendee the attendee to look for
     * @return the active registration, or null if there is none
     */
    private Registration findActiveRegistration(Attendee attendee) {
        for (Registration registration : registrations) {
            if (registration.isActive() && registration.getAttendee().equals(attendee)) {
                return registration;
            }
        }
        return null;
    }

    /**
     * Registers an attendee for this event.
     *
     * @param attendee the attendee who is registering
     * @param registrationId the identifier to give the new registration
     * @param timestamp when the registration is made
     * @return the new ACTIVE registration
     * @throws EventNotOpenException if the event is CLOSED or CANCELED
     * @throws DuplicateRegistrationException if the attendee already holds an
     *         active registration for this event
     * @throws EventCapacityExceededException if the event is full
     */
    Registration register(Attendee attendee, String registrationId, LocalDateTime timestamp) {
        if (!isOpen()) {
            throw new EventNotOpenException(
                    "Event " + eventId + " is " + status + " and is not accepting registrations");
        }
        if (hasActiveRegistrationFor(attendee)) {
            throw new DuplicateRegistrationException("Attendee " + attendee.getAttendeeId()
                    + " is already registered for event " + eventId);
        }
        if (isFull()) {
            throw new EventCapacityExceededException(
                    "Event " + eventId + " is full (capacity " + maxCapacity + ")");
        }
        Registration registration = new Registration(registrationId, attendee, this, timestamp);
        registrations.add(registration);
        return registration;
    }

    /**
     * Changes the event's details. Changes are allowed only before the event's
     * date and only while the event is not canceled.
     *
     * @param newName the new name
     * @param newDescription the new description
     * @param newLocation the new location
     * @param newDateTime the new date and time; must not be in the past
     * @param newMaxCapacity the new capacity; must be at least 1 and no lower
     *        than the number of active registrations
     * @param now the current date and time
     * @throws IllegalArgumentException if any value is null or blank, or the
     *         capacity is less than 1
     * @throws InvalidEventUpdateException if the event is canceled, its date
     *         has been reached, the new date is in the past, or the new
     *         capacity is below the number of active registrations
     */
    void update(String newName, String newDescription, String newLocation,
            LocalDateTime newDateTime, int newMaxCapacity, LocalDateTime now) {
        String checkedName = Validation.requireText(newName, "name");
        String checkedDescription = Validation.requireText(newDescription, "description");
        String checkedLocation = Validation.requireText(newLocation, "location");
        Validation.requireNonNull(newDateTime, "dateTime");
        Validation.requireNonNull(now, "now");
        validateCapacity(newMaxCapacity);

        if (status == EventStatus.CANCELED) {
            throw new InvalidEventUpdateException("Event " + eventId + " is canceled and cannot be modified");
        }
        if (!now.toLocalDate().isBefore(dateTime.toLocalDate())) {
            throw new InvalidEventUpdateException("Event " + eventId
                    + " can only be modified before its date (" + dateTime.toLocalDate() + ")");
        }
        if (newDateTime.isBefore(now)) {
            throw new InvalidEventUpdateException("Event " + eventId + " cannot be moved to a past date");
        }
        int active = getActiveRegistrationCount();
        if (newMaxCapacity < active) {
            throw new InvalidEventUpdateException("Event " + eventId + " capacity cannot be lowered to "
                    + newMaxCapacity + " because " + active + " attendees are registered");
        }

        name = checkedName;
        description = checkedDescription;
        location = checkedLocation;
        dateTime = newDateTime;
        maxCapacity = newMaxCapacity;
    }

    /**
     * Closes the event so it accepts no more registrations. Existing
     * registrations stay active.
     *
     * @throws InvalidEventStateException if the event is not OPEN
     */
    void close() {
        if (status != EventStatus.OPEN) {
            throw new InvalidEventStateException(
                    "Event " + eventId + " is " + status + "; only an OPEN event can be closed");
        }
        status = EventStatus.CLOSED;
    }

    /**
     * Cancels the event. A canceled event accepts no registrations and can
     * no longer be modified.
     *
     * @throws InvalidEventStateException if the event is already canceled
     */
    void cancel() {
        if (status == EventStatus.CANCELED) {
            throw new InvalidEventStateException("Event " + eventId + " is already canceled");
        }
        status = EventStatus.CANCELED;
    }

    /**
     * Compares events by identifier.
     *
     * @param other the object to compare with
     * @return true if {@code other} is an event with the same identifier
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        return eventId.equals(((Event) other).eventId);
    }

    /**
     * Returns a hash code based on the identifier, consistent with
     * {@link #equals(Object)}.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(eventId);
    }

    /**
     * Returns a short readable description of the event.
     *
     * @return the identifier, name, date, status and seats taken
     */
    @Override
    public String toString() {
        return "Event[" + eventId + ", " + name + ", " + dateTime + ", " + status + ", "
                + getActiveRegistrationCount() + "/" + maxCapacity + "]";
    }
}
