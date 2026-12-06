package org.howard.edu.lsp.project;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 tests for {@link EventRegistrationSystem}. Each nested class covers
 * one functional requirement from the project description; the last one walks
 * through the business rules end to end.
 *
 * <p>The system uses a fixed clock set to {@link #NOW}, so date checks and
 * registration timestamps are predictable.</p>
 */
@DisplayName("EventRegistrationSystem")
class EventRegistrationSystemTest {

    /**
     * Creates the test class; JUnit calls this before each test.
     */
    EventRegistrationSystemTest() {
    }

    /** The fixed "current" time for every test: December 1, 2026, 10:00. */
    private static final LocalDateTime NOW = LocalDateTime.of(2026, 12, 1, 10, 0);

    /** When the sample event is held: two weeks after {@link #NOW}. */
    private static final LocalDateTime EVENT_TIME = LocalDateTime.of(2026, 12, 15, 19, 0);

    /** The system under test; rebuilt before each test. */
    private EventRegistrationSystem system;

    /**
     * Creates a system whose clock always reads the given time.
     *
     * @param time the date and time the clock should report
     * @return a new, empty system
     */
    private static EventRegistrationSystem systemAt(LocalDateTime time) {
        Instant instant = time.toInstant(ZoneOffset.UTC);
        return new EventRegistrationSystem(Clock.fixed(instant, ZoneOffset.UTC));
    }

    /**
     * Builds a fresh system before each test.
     */
    @BeforeEach
    void setUp() {
        system = systemAt(NOW);
    }

    /**
     * Creates an event with the given identifier and capacity.
     *
     * @param eventId the event identifier
     * @param capacity the maximum capacity
     * @return the new event
     */
    private Event createEvent(String eventId, int capacity) {
        return system.createEvent(eventId, "Event " + eventId, "Description of " + eventId,
                "Blackburn Center", EVENT_TIME, capacity);
    }

    /**
     * Creates an attendee with the given identifier.
     *
     * @param attendeeId the attendee identifier
     * @return the new attendee
     */
    private Attendee createAttendee(String attendeeId) {
        return system.createAttendee(attendeeId, "First" + attendeeId, "Last" + attendeeId,
                attendeeId.toLowerCase() + "@bison.howard.edu");
    }

    /** Requirement: create new events; no duplicate event identifiers. */
    @Nested
    @DisplayName("creating events")
    class CreateEvent {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        CreateEvent() {
        }

        /** A new event is stored, OPEN and retrievable. */
        @Test
        @DisplayName("creates an OPEN event that can be retrieved")
        void createsOpenEvent() {
            Event event = system.createEvent("E1", "Yardfest", "Homecoming concert", "The Yard", EVENT_TIME, 500);
            assertAll(
                    () -> assertEquals("E1", event.getEventId()),
                    () -> assertEquals("Yardfest", event.getName()),
                    () -> assertEquals("Homecoming concert", event.getDescription()),
                    () -> assertEquals("The Yard", event.getLocation()),
                    () -> assertEquals(EVENT_TIME, event.getDateTime()),
                    () -> assertEquals(500, event.getMaxCapacity()),
                    () -> assertEquals(EventStatus.OPEN, event.getStatus()),
                    () -> assertSame(event, system.getEvent("E1")));
        }

        /** A second event with the same identifier is rejected; the first is kept. */
        @Test
        @DisplayName("rejects a duplicate event identifier")
        void rejectsDuplicateId() {
            Event original = createEvent("E1", 10);
            assertThrows(DuplicateEventException.class,
                    () -> system.createEvent("E1", "Other", "Other", "Other", EVENT_TIME, 5));
            assertSame(original, system.getEvent("E1"));
            assertEquals(1, system.getAllEvents().size());
        }

        /** Identifiers that differ only by surrounding spaces are duplicates. */
        @Test
        @DisplayName("treats identifiers with extra spaces as duplicates")
        void rejectsDuplicateIdWithSpaces() {
            createEvent("E1", 10);
            assertThrows(DuplicateEventException.class,
                    () -> system.createEvent(" E1 ", "Other", "Other", "Other", EVENT_TIME, 5));
        }

        /** Invalid values are rejected and nothing is stored. */
        @Test
        @DisplayName("rejects invalid values without storing anything")
        void rejectsInvalidValues() {
            assertThrows(IllegalArgumentException.class,
                    () -> system.createEvent(null, "N", "D", "L", EVENT_TIME, 5));
            assertThrows(IllegalArgumentException.class,
                    () -> system.createEvent("E1", "N", "D", "L", EVENT_TIME, 0));
            assertTrue(system.getAllEvents().isEmpty());
        }
    }

    /** Requirement: retrieve event information. */
    @Nested
    @DisplayName("retrieving events")
    class RetrieveEvent {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        RetrieveEvent() {
        }

        /** Events are found by identifier, with surrounding spaces ignored. */
        @Test
        @DisplayName("finds an event by identifier")
        void findsById() {
            Event event = createEvent("E1", 10);
            assertSame(event, system.getEvent("E1"));
            assertSame(event, system.getEvent("  E1  "));
        }

        /** Unknown and null identifiers are reported as not found. */
        @Test
        @DisplayName("reports an unknown identifier")
        void unknownIdThrows() {
            createEvent("E1", 10);
            assertThrows(EventNotFoundException.class, () -> system.getEvent("E2"));
            assertThrows(EventNotFoundException.class, () -> system.getEvent("e1"));
            assertThrows(EventNotFoundException.class, () -> system.getEvent(null));
        }

        /** All events are listed in creation order; the list is read-only. */
        @Test
        @DisplayName("lists all events in creation order")
        void listsAllEvents() {
            assertTrue(system.getAllEvents().isEmpty());
            Event first = createEvent("E1", 10);
            Event second = createEvent("E2", 10);
            List<Event> all = system.getAllEvents();
            assertEquals(List.of(first, second), all);
            assertThrows(UnsupportedOperationException.class, () -> all.add(first));
        }
    }

    /** Requirement: modify event information prior to the event date. */
    @Nested
    @DisplayName("updating events")
    class UpdateEvent {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        UpdateEvent() {
        }

        /** Every field can change before the event date. */
        @Test
        @DisplayName("updates every field before the event date")
        void updatesFields() {
            createEvent("E1", 10);
            LocalDateTime newTime = EVENT_TIME.plusDays(2);
            Event updated = system.updateEvent("E1", "New name", "New description", "Cramton Auditorium",
                    newTime, 25);
            assertAll(
                    () -> assertEquals("New name", updated.getName()),
                    () -> assertEquals("New description", updated.getDescription()),
                    () -> assertEquals("Cramton Auditorium", updated.getLocation()),
                    () -> assertEquals(newTime, updated.getDateTime()),
                    () -> assertEquals(25, updated.getMaxCapacity()),
                    () -> assertSame(updated, system.getEvent("E1")));
        }

        /** Updating an unknown event is reported as not found. */
        @Test
        @DisplayName("reports an unknown event")
        void unknownEventThrows() {
            assertThrows(EventNotFoundException.class,
                    () -> system.updateEvent("E9", "N", "D", "L", EVENT_TIME, 5));
        }

        /** Once the event date arrives, changes are rejected. */
        @Test
        @DisplayName("rejects changes on or after the event date")
        void rejectsOnEventDate() {
            EventRegistrationSystem onEventDay = systemAt(EVENT_TIME.withHour(9));
            onEventDay.createEvent("E1", "N", "D", "L", EVENT_TIME, 10);
            assertThrows(InvalidEventUpdateException.class,
                    () -> onEventDay.updateEvent("E1", "Changed", "D", "L", EVENT_TIME, 10));
            assertEquals("N", onEventDay.getEvent("E1").getName());

            EventRegistrationSystem afterEvent = systemAt(EVENT_TIME.plusDays(1));
            afterEvent.createEvent("E1", "N", "D", "L", EVENT_TIME, 10);
            assertThrows(InvalidEventUpdateException.class,
                    () -> afterEvent.updateEvent("E1", "Changed", "D", "L", EVENT_TIME.plusDays(5), 10));
        }

        /** A canceled event cannot be changed. */
        @Test
        @DisplayName("rejects changes to a canceled event")
        void rejectsCanceled() {
            createEvent("E1", 10);
            system.cancelEvent("E1");
            assertThrows(InvalidEventUpdateException.class,
                    () -> system.updateEvent("E1", "N", "D", "L", EVENT_TIME, 10));
        }

        /** Capacity cannot drop below the number already registered. */
        @Test
        @DisplayName("rejects a capacity below current registrations")
        void rejectsCapacityBelowRegistrations() {
            createEvent("E1", 5);
            createAttendee("A1");
            createAttendee("A2");
            system.registerAttendee("A1", "E1");
            system.registerAttendee("A2", "E1");
            assertThrows(InvalidEventUpdateException.class,
                    () -> system.updateEvent("E1", "N", "D", "L", EVENT_TIME, 1));
            assertEquals(5, system.getEvent("E1").getMaxCapacity());
        }

        /** Raising the capacity of a full event opens seats again. */
        @Test
        @DisplayName("raising capacity of a full event allows more registrations")
        void raisingCapacityAddsSeats() {
            createEvent("E1", 1);
            createAttendee("A1");
            createAttendee("A2");
            system.registerAttendee("A1", "E1");
            assertThrows(EventCapacityExceededException.class, () -> system.registerAttendee("A2", "E1"));
            system.updateEvent("E1", "N", "D", "L", EVENT_TIME, 2);
            assertTrue(system.registerAttendee("A2", "E1").isActive());
        }
    }

    /** Requirement: close an event, preventing additional registrations. */
    @Nested
    @DisplayName("closing events")
    class CloseEvent {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        CloseEvent() {
        }

        /** Closing an OPEN event marks it CLOSED and blocks registration. */
        @Test
        @DisplayName("closes an OPEN event and blocks new registrations")
        void closesAndBlocks() {
            createEvent("E1", 10);
            createAttendee("A1");
            Event closed = system.closeEvent("E1");
            assertEquals(EventStatus.CLOSED, closed.getStatus());
            assertThrows(EventNotOpenException.class, () -> system.registerAttendee("A1", "E1"));
            assertTrue(system.getAttendeesForEvent("E1").isEmpty());
        }

        /** Existing registrations survive the close. */
        @Test
        @DisplayName("keeps existing registrations")
        void keepsRegistrations() {
            createEvent("E1", 10);
            Attendee attendee = createAttendee("A1");
            system.registerAttendee("A1", "E1");
            system.closeEvent("E1");
            assertEquals(List.of(attendee), system.getAttendeesForEvent("E1"));
        }

        /** Closing a CLOSED or CANCELED event is rejected. */
        @Test
        @DisplayName("rejects closing an event that is not OPEN")
        void rejectsWhenNotOpen() {
            createEvent("E1", 10);
            system.closeEvent("E1");
            assertThrows(InvalidEventStateException.class, () -> system.closeEvent("E1"));

            createEvent("E2", 10);
            system.cancelEvent("E2");
            assertThrows(InvalidEventStateException.class, () -> system.closeEvent("E2"));
            assertEquals(EventStatus.CANCELED, system.getEvent("E2").getStatus());
        }

        /** Closing an unknown event is reported as not found. */
        @Test
        @DisplayName("reports an unknown event")
        void unknownEventThrows() {
            assertThrows(EventNotFoundException.class, () -> system.closeEvent("E9"));
        }
    }

    /** Requirement: cancel an event. */
    @Nested
    @DisplayName("canceling events")
    class CancelEvent {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        CancelEvent() {
        }

        /** Canceling an OPEN event marks it CANCELED and blocks registration. */
        @Test
        @DisplayName("cancels an OPEN event and blocks new registrations")
        void cancelsOpenEvent() {
            createEvent("E1", 10);
            createAttendee("A1");
            assertEquals(EventStatus.CANCELED, system.cancelEvent("E1").getStatus());
            assertThrows(EventNotOpenException.class, () -> system.registerAttendee("A1", "E1"));
        }

        /** A CLOSED event can also be canceled. */
        @Test
        @DisplayName("cancels a CLOSED event")
        void cancelsClosedEvent() {
            createEvent("E1", 10);
            system.closeEvent("E1");
            assertEquals(EventStatus.CANCELED, system.cancelEvent("E1").getStatus());
        }

        /** Canceling twice is rejected. */
        @Test
        @DisplayName("rejects canceling twice")
        void rejectsTwice() {
            createEvent("E1", 10);
            system.cancelEvent("E1");
            assertThrows(InvalidEventStateException.class, () -> system.cancelEvent("E1"));
        }

        /** Canceling an unknown event is reported as not found. */
        @Test
        @DisplayName("reports an unknown event")
        void unknownEventThrows() {
            assertThrows(EventNotFoundException.class, () -> system.cancelEvent("E9"));
        }
    }

    /** Requirement: create attendee records; no duplicate attendee identifiers. */
    @Nested
    @DisplayName("creating attendees")
    class CreateAttendee {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        CreateAttendee() {
        }

        /** A new attendee is stored and retrievable. */
        @Test
        @DisplayName("creates an attendee that can be retrieved")
        void createsAttendee() {
            Attendee attendee = system.createAttendee("A1", "Jordan", "Lee", "jordan.lee@bison.howard.edu");
            assertEquals("A1", attendee.getAttendeeId());
            assertEquals("Jordan", attendee.getFirstName());
            assertEquals("Lee", attendee.getLastName());
            assertEquals("jordan.lee@bison.howard.edu", attendee.getEmail());
            assertSame(attendee, system.getAttendee("A1"));
        }

        /** A second attendee with the same identifier is rejected. */
        @Test
        @DisplayName("rejects a duplicate attendee identifier")
        void rejectsDuplicateId() {
            Attendee original = createAttendee("A1");
            assertThrows(DuplicateAttendeeException.class,
                    () -> system.createAttendee("A1", "Other", "Person", "other@howard.edu"));
            assertSame(original, system.getAttendee("A1"));
            assertEquals(1, system.getAllAttendees().size());
        }

        /** Invalid values are rejected and nothing is stored. */
        @Test
        @DisplayName("rejects invalid values without storing anything")
        void rejectsInvalidValues() {
            assertThrows(IllegalArgumentException.class, () -> system.createAttendee("A1", "", "Lee", "a@b.edu"));
            assertThrows(IllegalArgumentException.class,
                    () -> system.createAttendee("A1", "Jordan", "Lee", "not-an-email"));
            assertTrue(system.getAllAttendees().isEmpty());
        }
    }

    /** Requirement: retrieve attendee information. */
    @Nested
    @DisplayName("retrieving attendees")
    class RetrieveAttendee {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        RetrieveAttendee() {
        }

        /** Attendees are found by identifier. */
        @Test
        @DisplayName("finds an attendee by identifier")
        void findsById() {
            Attendee attendee = createAttendee("A1");
            assertSame(attendee, system.getAttendee("A1"));
            assertSame(attendee, system.getAttendee(" A1 "));
        }

        /** Unknown and null identifiers are reported as not found. */
        @Test
        @DisplayName("reports an unknown identifier")
        void unknownIdThrows() {
            assertThrows(AttendeeNotFoundException.class, () -> system.getAttendee("A9"));
            assertThrows(AttendeeNotFoundException.class, () -> system.getAttendee(null));
        }

        /** All attendees are listed in creation order; the list is read-only. */
        @Test
        @DisplayName("lists all attendees in creation order")
        void listsAll() {
            Attendee first = createAttendee("A1");
            Attendee second = createAttendee("A2");
            List<Attendee> all = system.getAllAttendees();
            assertEquals(List.of(first, second), all);
            assertThrows(UnsupportedOperationException.class, () -> all.remove(0));
        }
    }

    /** Requirement: register an attendee only when every condition holds. */
    @Nested
    @DisplayName("registering attendees")
    class Register {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        Register() {
        }

        /** A valid registration is ACTIVE, timestamped and retrievable. */
        @Test
        @DisplayName("creates an ACTIVE, timestamped registration")
        void createsRegistration() {
            Event event = createEvent("E1", 10);
            Attendee attendee = createAttendee("A1");
            Registration registration = system.registerAttendee("A1", "E1");
            assertAll(
                    () -> assertEquals("REG-1", registration.getRegistrationId()),
                    () -> assertSame(attendee, registration.getAttendee()),
                    () -> assertSame(event, registration.getEvent()),
                    () -> assertEquals(NOW, registration.getTimestamp()),
                    () -> assertEquals(RegistrationStatus.ACTIVE, registration.getStatus()),
                    () -> assertSame(registration, system.getRegistration("REG-1")),
                    () -> assertEquals(9, event.getAvailableSeats()));
        }

        /** Each registration gets a new, unique identifier. */
        @Test
        @DisplayName("gives every registration a unique identifier")
        void uniqueIds() {
            createEvent("E1", 10);
            createEvent("E2", 10);
            createAttendee("A1");
            createAttendee("A2");
            String first = system.registerAttendee("A1", "E1").getRegistrationId();
            String second = system.registerAttendee("A2", "E1").getRegistrationId();
            String third = system.registerAttendee("A1", "E2").getRegistrationId();
            assertEquals(List.of("REG-1", "REG-2", "REG-3"), List.of(first, second, third));
        }

        /** A failed registration does not use up an identifier. */
        @Test
        @DisplayName("a rejected registration does not consume an identifier")
        void failureDoesNotConsumeId() {
            createEvent("E1", 1);
            createAttendee("A1");
            createAttendee("A2");
            system.registerAttendee("A1", "E1");
            assertThrows(EventCapacityExceededException.class, () -> system.registerAttendee("A2", "E1"));
            system.updateEvent("E1", "N", "D", "L", EVENT_TIME, 2);
            assertEquals("REG-2", system.registerAttendee("A2", "E1").getRegistrationId());
        }

        /** The attendee must exist. */
        @Test
        @DisplayName("rejects an unknown attendee")
        void unknownAttendee() {
            createEvent("E1", 10);
            assertThrows(AttendeeNotFoundException.class, () -> system.registerAttendee("A9", "E1"));
            assertEquals(0, system.getEvent("E1").getActiveRegistrationCount());
        }

        /** The event must exist. */
        @Test
        @DisplayName("rejects an unknown event")
        void unknownEvent() {
            createAttendee("A1");
            assertThrows(EventNotFoundException.class, () -> system.registerAttendee("A1", "E9"));
            assertTrue(system.getEventsForAttendee("A1").isEmpty());
        }

        /** The attendee may not register twice for the same event. */
        @Test
        @DisplayName("rejects a second registration for the same event")
        void duplicate() {
            createEvent("E1", 10);
            createAttendee("A1");
            system.registerAttendee("A1", "E1");
            assertThrows(DuplicateRegistrationException.class, () -> system.registerAttendee("A1", "E1"));
            assertEquals(1, system.getAttendeesForEvent("E1").size());
        }

        /** The same attendee may register for several different events. */
        @Test
        @DisplayName("allows one attendee to register for different events")
        void differentEvents() {
            Event first = createEvent("E1", 10);
            Event second = createEvent("E2", 10);
            createAttendee("A1");
            system.registerAttendee("A1", "E1");
            system.registerAttendee("A1", "E2");
            assertEquals(List.of(first, second), system.getEventsForAttendee("A1"));
        }

        /** Exactly filling capacity works; one more is rejected. */
        @Test
        @DisplayName("fills to capacity exactly and no further")
        void capacityBoundary() {
            Event event = createEvent("E1", 3);
            for (int i = 1; i <= 4; i++) {
                createAttendee("A" + i);
            }
            system.registerAttendee("A1", "E1");
            system.registerAttendee("A2", "E1");
            system.registerAttendee("A3", "E1");
            assertTrue(event.isFull());
            assertThrows(EventCapacityExceededException.class, () -> system.registerAttendee("A4", "E1"));
            assertEquals(3, event.getActiveRegistrationCount());
        }

        /** An event with capacity 1 holds exactly one attendee. */
        @Test
        @DisplayName("handles an event with capacity 1")
        void capacityOne() {
            createEvent("E1", 1);
            createAttendee("A1");
            createAttendee("A2");
            system.registerAttendee("A1", "E1");
            assertThrows(EventCapacityExceededException.class, () -> system.registerAttendee("A2", "E1"));
        }

        /** Unknown registration identifiers are reported as not found. */
        @Test
        @DisplayName("reports an unknown registration identifier")
        void unknownRegistration() {
            assertThrows(RegistrationNotFoundException.class, () -> system.getRegistration("REG-99"));
            assertThrows(RegistrationNotFoundException.class, () -> system.getRegistration(null));
        }
    }

    /** Requirement: cancel a registration; canceling frees capacity. */
    @Nested
    @DisplayName("canceling registrations")
    class CancelRegistration {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        CancelRegistration() {
        }

        /** Canceling marks the registration CANCELED and frees the seat. */
        @Test
        @DisplayName("cancels and frees the seat")
        void cancelsAndFreesSeat() {
            Event event = createEvent("E1", 1);
            createAttendee("A1");
            createAttendee("A2");
            Registration registration = system.registerAttendee("A1", "E1");
            assertTrue(event.isFull());

            Registration canceled = system.cancelRegistration(registration.getRegistrationId());
            assertSame(registration, canceled);
            assertEquals(RegistrationStatus.CANCELED, canceled.getStatus());
            assertEquals(1, event.getAvailableSeats());
            assertTrue(system.registerAttendee("A2", "E1").isActive());
        }

        /** A canceled registration is still retrievable for history. */
        @Test
        @DisplayName("keeps the canceled registration on record")
        void keepsHistory() {
            createEvent("E1", 5);
            createAttendee("A1");
            Registration registration = system.registerAttendee("A1", "E1");
            system.cancelRegistration("REG-1");
            assertSame(registration, system.getRegistration("REG-1"));
            assertFalse(system.getRegistration("REG-1").isActive());
        }

        /** After canceling, the attendee may register again with a new registration. */
        @Test
        @DisplayName("lets the attendee register again after canceling")
        void reRegisterAfterCancel() {
            createEvent("E1", 5);
            Attendee attendee = createAttendee("A1");
            Registration first = system.registerAttendee("A1", "E1");
            system.cancelRegistration(first.getRegistrationId());
            Registration second = system.registerAttendee("A1", "E1");
            assertNotEquals(first.getRegistrationId(), second.getRegistrationId());
            assertTrue(second.isActive());
            assertEquals(List.of(attendee), system.getAttendeesForEvent("E1"));
        }

        /** Canceling twice is rejected. */
        @Test
        @DisplayName("rejects canceling twice")
        void rejectsTwice() {
            createEvent("E1", 5);
            createAttendee("A1");
            system.registerAttendee("A1", "E1");
            system.cancelRegistration("REG-1");
            assertThrows(InvalidRegistrationStateException.class, () -> system.cancelRegistration("REG-1"));
        }

        /** Canceling an unknown registration is reported as not found. */
        @Test
        @DisplayName("reports an unknown registration")
        void unknownRegistration() {
            assertThrows(RegistrationNotFoundException.class, () -> system.cancelRegistration("REG-1"));
        }

        /** A registration for a closed event can still be canceled. */
        @Test
        @DisplayName("cancels a registration for a closed event")
        void cancelForClosedEvent() {
            Event event = createEvent("E1", 5);
            createAttendee("A1");
            system.registerAttendee("A1", "E1");
            system.closeEvent("E1");
            system.cancelRegistration("REG-1");
            assertEquals(0, event.getActiveRegistrationCount());
        }
    }

    /** Requirements: list attendees for an event, and events for an attendee. */
    @Nested
    @DisplayName("queries")
    class Queries {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        Queries() {
        }

        /** Shared fixture: three events, three attendees, a mix of registrations. */
        private Attendee a1;

        /** Second fixture attendee. */
        private Attendee a2;

        /** Third fixture attendee, who registers for nothing. */
        private Attendee a3;

        /** First fixture event. */
        private Event e1;

        /** Second fixture event. */
        private Event e2;

        /** Third fixture event, with no registrations. */
        private Event e3;

        /**
         * Builds the shared fixture: A1 and A2 register for E1, A1 for E2.
         */
        @BeforeEach
        void setUpRegistrations() {
            e1 = createEvent("E1", 10);
            e2 = createEvent("E2", 10);
            e3 = createEvent("E3", 10);
            a1 = createAttendee("A1");
            a2 = createAttendee("A2");
            a3 = createAttendee("A3");
            system.registerAttendee("A1", "E1");
            system.registerAttendee("A2", "E1");
            system.registerAttendee("A1", "E2");
        }

        /** Attendees for an event are listed in registration order. */
        @Test
        @DisplayName("lists attendees registered for an event")
        void attendeesForEvent() {
            assertEquals(List.of(a1, a2), system.getAttendeesForEvent("E1"));
            assertEquals(List.of(a1), system.getAttendeesForEvent("E2"));
            assertTrue(system.getAttendeesForEvent("E3").isEmpty());
        }

        /** Events for an attendee are listed in registration order. */
        @Test
        @DisplayName("lists events an attendee is registered for")
        void eventsForAttendee() {
            assertEquals(List.of(e1, e2), system.getEventsForAttendee("A1"));
            assertEquals(List.of(e1), system.getEventsForAttendee("A2"));
            assertTrue(system.getEventsForAttendee("A3").isEmpty());
        }

        /** Canceled registrations drop out of both lists. */
        @Test
        @DisplayName("leaves out canceled registrations")
        void excludesCanceled() {
            system.cancelRegistration("REG-1");
            assertEquals(List.of(a2), system.getAttendeesForEvent("E1"));
            assertEquals(List.of(e2), system.getEventsForAttendee("A1"));
            assertNotNull(e3);
            assertNotNull(a3);
        }

        /** Query results cannot be used to change the system. */
        @Test
        @DisplayName("returns read-only lists")
        void readOnly() {
            assertThrows(UnsupportedOperationException.class, () -> system.getAttendeesForEvent("E1").clear());
            assertThrows(UnsupportedOperationException.class, () -> system.getEventsForAttendee("A1").clear());
            assertEquals(2, system.getAttendeesForEvent("E1").size());
        }

        /** Queries for unknown identifiers are reported as not found. */
        @Test
        @DisplayName("reports unknown identifiers")
        void unknownIds() {
            assertThrows(EventNotFoundException.class, () -> system.getAttendeesForEvent("E9"));
            assertThrows(AttendeeNotFoundException.class, () -> system.getEventsForAttendee("A9"));
        }
    }

    /** A full scenario touching every business rule in sequence. */
    @Nested
    @DisplayName("business rules end to end")
    class EndToEnd {

        /**
         * Creates the nested test group; JUnit calls this before each test.
         */
        EndToEnd() {
        }

        /**
         * Runs the full registration life cycle for a two-seat event and checks
         * every business rule along the way.
         */
        @Test
        @DisplayName("enforces every business rule across a full life cycle")
        void fullLifeCycle() {
            Event event = system.createEvent("HU-HC-01", "Homecoming Step Show", "Annual step show",
                    "Burr Gymnasium", EVENT_TIME, 2);
            system.createAttendee("H01", "Jordan", "Lee", "jl@howard.edu");
            system.createAttendee("H02", "Taylor", "Brooks", "tb@howard.edu");
            system.createAttendee("H03", "Morgan", "Reed", "mr@howard.edu");

            // No duplicate identifiers.
            assertThrows(DuplicateEventException.class, () -> createEvent("HU-HC-01", 5));
            assertThrows(DuplicateAttendeeException.class, () -> createAttendee("H01"));

            // Fill the event; no duplicate registration; capacity never exceeded.
            Registration first = system.registerAttendee("H01", "HU-HC-01");
            assertThrows(DuplicateRegistrationException.class, () -> system.registerAttendee("H01", "HU-HC-01"));
            system.registerAttendee("H02", "HU-HC-01");
            assertThrows(EventCapacityExceededException.class, () -> system.registerAttendee("H03", "HU-HC-01"));

            // Canceling a registration makes capacity available again.
            system.cancelRegistration(first.getRegistrationId());
            system.registerAttendee("H03", "HU-HC-01");
            assertEquals(List.of("H02", "H03"),
                    system.getAttendeesForEvent("HU-HC-01").stream().map(Attendee::getAttendeeId).toList());

            // Closed and canceled events accept no new registrations.
            system.cancelRegistration("REG-2");
            system.closeEvent("HU-HC-01");
            assertThrows(EventNotOpenException.class, () -> system.registerAttendee("H01", "HU-HC-01"));
            system.cancelEvent("HU-HC-01");
            assertThrows(EventNotOpenException.class, () -> system.registerAttendee("H01", "HU-HC-01"));

            assertEquals(EventStatus.CANCELED, event.getStatus());
            assertEquals(1, event.getActiveRegistrationCount());
        }
    }
}
