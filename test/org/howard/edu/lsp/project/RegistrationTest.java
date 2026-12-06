package org.howard.edu.lsp.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

import org.howard.edu.lsp.project.exception.InvalidRegistrationStateException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 tests for {@link Registration}: construction, status changes,
 * equality and text output.
 */
@DisplayName("Registration")
class RegistrationTest {

    /**
     * Creates the test class; JUnit calls this before each test.
     */
    RegistrationTest() {
    }

    /** The time used as every registration's timestamp. */
    private static final LocalDateTime TIMESTAMP = LocalDateTime.of(2026, 12, 1, 10, 0);

    /** An attendee shared by the tests; rebuilt before each test. */
    private Attendee attendee;

    /** An event shared by the tests; rebuilt before each test. */
    private Event event;

    /**
     * Builds a fresh attendee and event before each test.
     */
    @BeforeEach
    void setUp() {
        attendee = new Attendee("A1", "Jordan", "Lee", "jl@howard.edu");
        event = new Event("E1", "Homecoming Kickoff", "Opening night", "Cramton Auditorium",
                LocalDateTime.of(2026, 12, 15, 19, 0), 10);
    }

    /** A new registration is ACTIVE and stores every value it was given. */
    @Test
    @DisplayName("starts ACTIVE and stores its values")
    void newRegistrationIsActive() {
        Registration registration = new Registration("REG-1", attendee, event, TIMESTAMP);
        assertEquals("REG-1", registration.getRegistrationId());
        assertSame(attendee, registration.getAttendee());
        assertSame(event, registration.getEvent());
        assertEquals(TIMESTAMP, registration.getTimestamp());
        assertEquals(RegistrationStatus.ACTIVE, registration.getStatus());
        assertTrue(registration.isActive());
    }

    /** Canceling an active registration changes its status to CANCELED. */
    @Test
    @DisplayName("cancel changes the status to CANCELED")
    void cancelMarksCanceled() {
        Registration registration = new Registration("REG-1", attendee, event, TIMESTAMP);
        registration.cancel();
        assertEquals(RegistrationStatus.CANCELED, registration.getStatus());
        assertFalse(registration.isActive());
    }

    /** Canceling twice is rejected and leaves the status CANCELED. */
    @Test
    @DisplayName("cannot be canceled twice")
    void cancelTwiceThrows() {
        Registration registration = new Registration("REG-1", attendee, event, TIMESTAMP);
        registration.cancel();
        assertThrows(InvalidRegistrationStateException.class, registration::cancel);
        assertEquals(RegistrationStatus.CANCELED, registration.getStatus());
    }

    /** Every required value must be present. */
    @Test
    @DisplayName("rejects missing values")
    void rejectsMissingValues() {
        assertThrows(IllegalArgumentException.class, () -> new Registration(null, attendee, event, TIMESTAMP));
        assertThrows(IllegalArgumentException.class, () -> new Registration(" ", attendee, event, TIMESTAMP));
        assertThrows(IllegalArgumentException.class, () -> new Registration("REG-1", null, event, TIMESTAMP));
        assertThrows(IllegalArgumentException.class, () -> new Registration("REG-1", attendee, null, TIMESTAMP));
        assertThrows(IllegalArgumentException.class, () -> new Registration("REG-1", attendee, event, null));
    }

    /** Registrations with the same identifier are equal and share a hash code. */
    @Test
    @DisplayName("equality is based on identifier")
    void equalityUsesId() {
        Registration first = new Registration("REG-1", attendee, event, TIMESTAMP);
        Registration sameId = new Registration("REG-1", attendee, event, TIMESTAMP.plusDays(1));
        Registration differentId = new Registration("REG-2", attendee, event, TIMESTAMP);
        assertEquals(first, first);
        assertEquals(first, sameId);
        assertEquals(first.hashCode(), sameId.hashCode());
        assertNotEquals(first, differentId);
        assertNotEquals(first, null);
        assertNotEquals(first, "REG-1");
    }

    /** The text form names the identifier, attendee, event and status. */
    @Test
    @DisplayName("toString includes the key details")
    void toStringIncludesDetails() {
        String text = new Registration("REG-1", attendee, event, TIMESTAMP).toString();
        assertTrue(text.contains("REG-1"));
        assertTrue(text.contains("A1"));
        assertTrue(text.contains("E1"));
        assertTrue(text.contains("ACTIVE"));
    }
}
