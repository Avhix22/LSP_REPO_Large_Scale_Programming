package org.howard.edu.lsp.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.List;

import org.howard.edu.lsp.project.exception.DuplicateRegistrationException;
import org.howard.edu.lsp.project.exception.EventCapacityExceededException;
import org.howard.edu.lsp.project.exception.EventNotOpenException;
import org.howard.edu.lsp.project.exception.InvalidEventStateException;
import org.howard.edu.lsp.project.exception.InvalidEventUpdateException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * JUnit 5 tests for {@link Event}: construction, seat counting, the rules an
 * event enforces itself (status, capacity, duplicates, update limits),
 * equality and text output.
 */
@DisplayName("Event")
class EventTest {

    /**
     * Creates the test class; JUnit calls this before each test.
     */
    EventTest() {
    }

    /** The date and time the event is held. */
    private static final LocalDateTime EVENT_TIME = LocalDateTime.of(2026, 12, 15, 19, 0);

    /** "Now" for the tests: two weeks before the event. */
    private static final LocalDateTime NOW = LocalDateTime.of(2026, 12, 1, 10, 0);

    /** An event with two seats; rebuilt before each test. */
    private Event event;

    /** First test attendee. */
    private Attendee jordan;

    /** Second test attendee. */
    private Attendee taylor;

    /** Third test attendee. */
    private Attendee morgan;

    /**
     * Builds a fresh two-seat event and three attendees before each test.
     */
    @BeforeEach
    void setUp() {
        event = new Event("E1", "Homecoming Kickoff", "Opening night", "Cramton Auditorium", EVENT_TIME, 2);
        jordan = new Attendee("A1", "Jordan", "Lee", "jl@howard.edu");
        taylor = new Attendee("A2", "Taylor", "Brooks", "tb@howard.edu");
        morgan = new Attendee("A3", "Morgan", "Reed", "mr@howard.edu");
    }

    /**
     * Registers an attendee with a generated identifier.
     *
     * @param attendee the attendee to register
     * @return the new registration
     */
    private Registration register(Attendee attendee) {
        return event.register(attendee, "REG-" + attendee.getAttendeeId(), NOW);
    }

    /**
     * Updates the event, keeping the original name, description and location.
     *
     * @param dateTime the new date and time
     * @param capacity the new capacity
     * @param now the current date and time
     */
    private void update(LocalDateTime dateTime, int capacity, LocalDateTime now) {
        event.update(event.getName(), event.getDescription(), event.getLocation(), dateTime, capacity, now);
    }

    // ----- construction -----

    /** A new event is OPEN, stores its values and has every seat free. */
    @Test
    @DisplayName("starts OPEN with all seats available")
    void newEventIsOpenAndEmpty() {
        assertEquals("E1", event.getEventId());
        assertEquals("Homecoming Kickoff", event.getName());
        assertEquals("Opening night", event.getDescription());
        assertEquals("Cramton Auditorium", event.getLocation());
        assertEquals(EVENT_TIME, event.getDateTime());
        assertEquals(2, event.getMaxCapacity());
        assertEquals(EventStatus.OPEN, event.getStatus());
        assertTrue(event.isOpen());
        assertEquals(0, event.getActiveRegistrationCount());
        assertEquals(2, event.getAvailableSeats());
        assertFalse(event.isFull());
        assertTrue(event.getRegistrations().isEmpty());
        assertTrue(event.getRegisteredAttendees().isEmpty());
    }

    /** The smallest allowed capacity is 1. */
    @Test
    @DisplayName("accepts the minimum capacity of 1")
    void capacityOfOneIsAllowed() {
        Event small = new Event("E2", "Tutoring", "One on one", "Founders Library", EVENT_TIME, 1);
        assertEquals(1, small.getMaxCapacity());
    }

    /**
     * Capacities below 1 are rejected.
     *
     * @param capacity the invalid capacity
     */
    @ParameterizedTest
    @ValueSource(ints = {0, -1, Integer.MIN_VALUE})
    @DisplayName("rejects a capacity below 1")
    void rejectsCapacityBelowOne(int capacity) {
        assertThrows(IllegalArgumentException.class,
                () -> new Event("E2", "Name", "Description", "Location", EVENT_TIME, capacity));
    }

    /** Every text value and the date are required. */
    @Test
    @DisplayName("rejects missing values")
    void rejectsMissingValues() {
        assertThrows(IllegalArgumentException.class, () -> new Event(null, "N", "D", "L", EVENT_TIME, 5));
        assertThrows(IllegalArgumentException.class, () -> new Event(" ", "N", "D", "L", EVENT_TIME, 5));
        assertThrows(IllegalArgumentException.class, () -> new Event("E2", "", "D", "L", EVENT_TIME, 5));
        assertThrows(IllegalArgumentException.class, () -> new Event("E2", "N", null, "L", EVENT_TIME, 5));
        assertThrows(IllegalArgumentException.class, () -> new Event("E2", "N", "D", " ", EVENT_TIME, 5));
        assertThrows(IllegalArgumentException.class, () -> new Event("E2", "N", "D", "L", null, 5));
    }

    // ----- registration rules -----

    /** Registering takes a seat and records the attendee. */
    @Test
    @DisplayName("register takes a seat")
    void registerTakesSeat() {
        Registration registration = register(jordan);
        assertTrue(registration.isActive());
        assertEquals(1, event.getActiveRegistrationCount());
        assertEquals(1, event.getAvailableSeats());
        assertTrue(event.hasActiveRegistrationFor(jordan));
        assertFalse(event.hasActiveRegistrationFor(taylor));
        assertEquals(List.of(jordan), event.getRegisteredAttendees());
    }

    /** Filling the last seat makes the event full; one more is rejected. */
    @Test
    @DisplayName("capacity is never exceeded")
    void capacityIsNeverExceeded() {
        register(jordan);
        register(taylor);
        assertTrue(event.isFull());
        assertEquals(0, event.getAvailableSeats());
        assertThrows(EventCapacityExceededException.class, () -> register(morgan));
        assertEquals(2, event.getActiveRegistrationCount());
        assertFalse(event.hasActiveRegistrationFor(morgan));
    }

    /** The same attendee cannot hold two active registrations. */
    @Test
    @DisplayName("rejects a duplicate registration")
    void rejectsDuplicate() {
        register(jordan);
        assertThrows(DuplicateRegistrationException.class, () -> event.register(jordan, "REG-X", NOW));
        assertEquals(1, event.getActiveRegistrationCount());
    }

    /** A CLOSED event accepts no registrations. */
    @Test
    @DisplayName("a closed event rejects registrations")
    void closedEventRejectsRegistration() {
        event.close();
        assertThrows(EventNotOpenException.class, () -> register(jordan));
        assertTrue(event.getRegistrations().isEmpty());
    }

    /** A CANCELED event accepts no registrations. */
    @Test
    @DisplayName("a canceled event rejects registrations")
    void canceledEventRejectsRegistration() {
        event.cancel();
        assertThrows(EventNotOpenException.class, () -> register(jordan));
        assertTrue(event.getRegistrations().isEmpty());
    }

    /** Canceled registrations stay in history but free their seats. */
    @Test
    @DisplayName("a canceled registration frees its seat but stays in history")
    void canceledRegistrationFreesSeat() {
        Registration registration = register(jordan);
        register(taylor);
        registration.cancel();
        assertEquals(1, event.getActiveRegistrationCount());
        assertEquals(List.of(taylor), event.getRegisteredAttendees());
        assertEquals(2, event.getRegistrations().size());
        Registration again = register(morgan);
        assertTrue(again.isActive());
        assertTrue(event.isFull());
    }

    /** Lists handed out cannot be used to change the event. */
    @Test
    @DisplayName("returned lists cannot be modified")
    void returnedListsAreUnmodifiable() {
        register(jordan);
        assertThrows(UnsupportedOperationException.class, () -> event.getRegistrations().clear());
        assertThrows(UnsupportedOperationException.class, () -> event.getRegisteredAttendees().add(taylor));
        assertEquals(1, event.getActiveRegistrationCount());
    }

    // ----- status changes -----

    /** OPEN can become CLOSED; closing again is rejected. */
    @Test
    @DisplayName("close moves OPEN to CLOSED only")
    void closeTransitions() {
        event.close();
        assertEquals(EventStatus.CLOSED, event.getStatus());
        assertFalse(event.isOpen());
        assertThrows(InvalidEventStateException.class, event::close);
    }

    /** OPEN and CLOSED can both become CANCELED; canceling again is rejected. */
    @Test
    @DisplayName("cancel works from OPEN or CLOSED, but only once")
    void cancelTransitions() {
        event.cancel();
        assertEquals(EventStatus.CANCELED, event.getStatus());
        assertThrows(InvalidEventStateException.class, event::cancel);
        assertThrows(InvalidEventStateException.class, event::close);

        Event closedFirst = new Event("E2", "N", "D", "L", EVENT_TIME, 3);
        closedFirst.close();
        closedFirst.cancel();
        assertEquals(EventStatus.CANCELED, closedFirst.getStatus());
    }

    /** Closing keeps existing registrations active. */
    @Test
    @DisplayName("closing keeps existing registrations")
    void closeKeepsRegistrations() {
        register(jordan);
        event.close();
        assertEquals(List.of(jordan), event.getRegisteredAttendees());
    }

    // ----- updates -----

    /** Before the event date every field can be changed. */
    @Test
    @DisplayName("update changes every field before the event date")
    void updateChangesFields() {
        LocalDateTime newTime = EVENT_TIME.plusDays(1);
        event.update("Homecoming Gala", "Formal evening", "Blackburn Center", newTime, 50, NOW);
        assertEquals("Homecoming Gala", event.getName());
        assertEquals("Formal evening", event.getDescription());
        assertEquals("Blackburn Center", event.getLocation());
        assertEquals(newTime, event.getDateTime());
        assertEquals(50, event.getMaxCapacity());
        assertEquals("E1", event.getEventId());
    }

    /** The day before the event is the last day changes are allowed. */
    @Test
    @DisplayName("update is allowed on the day before the event")
    void updateAllowedDayBefore() {
        LocalDateTime dayBefore = EVENT_TIME.minusDays(1).withHour(23).withMinute(59);
        update(EVENT_TIME, 5, dayBefore);
        assertEquals(5, event.getMaxCapacity());
    }

    /** On the event date, even before the start time, changes are rejected. */
    @Test
    @DisplayName("update is rejected on the event date")
    void updateRejectedOnEventDate() {
        LocalDateTime morningOf = EVENT_TIME.withHour(8);
        assertThrows(InvalidEventUpdateException.class, () -> update(EVENT_TIME, 5, morningOf));
        assertEquals(2, event.getMaxCapacity());
    }

    /** After the event date changes are rejected. */
    @Test
    @DisplayName("update is rejected after the event date")
    void updateRejectedAfterEventDate() {
        assertThrows(InvalidEventUpdateException.class,
                () -> update(EVENT_TIME.plusDays(10), 5, EVENT_TIME.plusDays(1)));
    }

    /** An event cannot be moved into the past. */
    @Test
    @DisplayName("update rejects a new date in the past")
    void updateRejectsPastDate() {
        assertThrows(InvalidEventUpdateException.class, () -> update(NOW.minusDays(1), 5, NOW));
        assertEquals(EVENT_TIME, event.getDateTime());
    }

    /** A canceled event cannot be changed. */
    @Test
    @DisplayName("update is rejected for a canceled event")
    void updateRejectedWhenCanceled() {
        event.cancel();
        assertThrows(InvalidEventUpdateException.class, () -> update(EVENT_TIME, 5, NOW));
    }

    /** A closed event can still be changed before its date, and stays closed. */
    @Test
    @DisplayName("update is allowed for a closed event")
    void updateAllowedWhenClosed() {
        event.close();
        update(EVENT_TIME, 10, NOW);
        assertEquals(10, event.getMaxCapacity());
        assertEquals(EventStatus.CLOSED, event.getStatus());
    }

    /** Capacity may drop to exactly the number registered, but not below. */
    @Test
    @DisplayName("capacity cannot drop below active registrations")
    void capacityCannotDropBelowRegistrations() {
        event.update("N", "D", "L", EVENT_TIME, 3, NOW);
        register(jordan);
        register(taylor);
        assertThrows(InvalidEventUpdateException.class, () -> update(EVENT_TIME, 1, NOW));
        assertEquals(3, event.getMaxCapacity());
        update(EVENT_TIME, 2, NOW);
        assertEquals(2, event.getMaxCapacity());
        assertTrue(event.isFull());
    }

    /** Invalid update values are rejected and nothing changes. */
    @Test
    @DisplayName("update rejects invalid values without partial changes")
    void updateRejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class, () -> event.update(" ", "D", "L", EVENT_TIME, 5, NOW));
        assertThrows(IllegalArgumentException.class, () -> event.update("N", null, "L", EVENT_TIME, 5, NOW));
        assertThrows(IllegalArgumentException.class, () -> event.update("N", "D", "", EVENT_TIME, 5, NOW));
        assertThrows(IllegalArgumentException.class, () -> event.update("N", "D", "L", null, 5, NOW));
        assertThrows(IllegalArgumentException.class, () -> event.update("N", "D", "L", EVENT_TIME, 0, NOW));
        assertEquals("Homecoming Kickoff", event.getName());
        assertEquals(2, event.getMaxCapacity());
    }

    // ----- equality and text -----

    /** Events with the same identifier are equal and share a hash code. */
    @Test
    @DisplayName("equality is based on identifier")
    void equalityUsesId() {
        Event sameId = new Event("E1", "Other", "Other", "Other", EVENT_TIME.plusDays(3), 99);
        Event differentId = new Event("E2", "Homecoming Kickoff", "Opening night", "Cramton Auditorium",
                EVENT_TIME, 2);
        assertEquals(event, event);
        assertEquals(event, sameId);
        assertEquals(event.hashCode(), sameId.hashCode());
        assertNotEquals(event, differentId);
        assertNotEquals(event, null);
        assertNotEquals(event, "E1");
    }

    /** The text form names the identifier, name, status and seats taken. */
    @Test
    @DisplayName("toString includes the key details")
    void toStringIncludesDetails() {
        register(jordan);
        String text = event.toString();
        assertTrue(text.contains("E1"));
        assertTrue(text.contains("Homecoming Kickoff"));
        assertTrue(text.contains("OPEN"));
        assertTrue(text.contains("1/2"));
    }
}
