package org.howard.edu.lsp.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * JUnit 5 tests for {@link Attendee}: construction, validation, equality and
 * text output.
 */
@DisplayName("Attendee")
class AttendeeTest {

    /**
     * Creates the test class; JUnit calls this before each test.
     */
    AttendeeTest() {
    }

    /**
     * Creates a valid attendee used by several tests.
     *
     * @return a new attendee with identifier A1
     */
    private static Attendee sampleAttendee() {
        return new Attendee("A1", "Jordan", "Lee", "jordan.lee@bison.howard.edu");
    }

    /** A valid attendee stores every value it was given. */
    @Test
    @DisplayName("stores identifier, names and email")
    void constructorStoresValues() {
        Attendee attendee = sampleAttendee();
        assertEquals("A1", attendee.getAttendeeId());
        assertEquals("Jordan", attendee.getFirstName());
        assertEquals("Lee", attendee.getLastName());
        assertEquals("jordan.lee@bison.howard.edu", attendee.getEmail());
    }

    /** Leading and trailing spaces are removed from every value. */
    @Test
    @DisplayName("trims surrounding spaces")
    void constructorTrimsValues() {
        Attendee attendee = new Attendee("  A1 ", " Jordan ", " Lee ", " jl@howard.edu ");
        assertEquals("A1", attendee.getAttendeeId());
        assertEquals("Jordan", attendee.getFirstName());
        assertEquals("Lee", attendee.getLastName());
        assertEquals("jl@howard.edu", attendee.getEmail());
    }

    /** The full name joins first and last name with a space. */
    @Test
    @DisplayName("builds the full name")
    void fullNameJoinsNames() {
        assertEquals("Jordan Lee", sampleAttendee().getFullName());
    }

    /**
     * A missing or blank identifier is rejected.
     *
     * @param id the invalid identifier
     */
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    @DisplayName("rejects a missing identifier")
    void rejectsMissingId(String id) {
        assertThrows(IllegalArgumentException.class, () -> new Attendee(id, "Jordan", "Lee", "jl@howard.edu"));
    }

    /**
     * A missing or blank first name is rejected.
     *
     * @param firstName the invalid first name
     */
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  "})
    @DisplayName("rejects a missing first name")
    void rejectsMissingFirstName(String firstName) {
        assertThrows(IllegalArgumentException.class, () -> new Attendee("A1", firstName, "Lee", "jl@howard.edu"));
    }

    /**
     * A missing or blank last name is rejected.
     *
     * @param lastName the invalid last name
     */
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  "})
    @DisplayName("rejects a missing last name")
    void rejectsMissingLastName(String lastName) {
        assertThrows(IllegalArgumentException.class, () -> new Attendee("A1", "Jordan", lastName, "jl@howard.edu"));
    }

    /**
     * Missing or malformed email addresses are rejected with a message.
     *
     * @param email the invalid email address
     */
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"  ", "jordan", "jordan@", "@howard.edu", "jordan@howard", "jo rdan@howard.edu",
            "a@b@howard.edu"})
    @DisplayName("rejects missing or malformed email addresses")
    void rejectsBadEmail(String email) {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> new Attendee("A1", "Jordan", "Lee", email));
        assertTrue(e.getMessage().contains("email"));
    }

    /** Attendees with the same identifier are equal and share a hash code. */
    @Test
    @DisplayName("equality is based on identifier")
    void equalityUsesId() {
        Attendee first = sampleAttendee();
        Attendee sameId = new Attendee("A1", "Other", "Person", "other@howard.edu");
        Attendee differentId = new Attendee("A2", "Jordan", "Lee", "jordan.lee@bison.howard.edu");
        assertEquals(first, first);
        assertEquals(first, sameId);
        assertEquals(first.hashCode(), sameId.hashCode());
        assertNotEquals(first, differentId);
        assertNotEquals(first, null);
        assertNotEquals(first, "A1");
    }

    /** The text form names the identifier, full name and email. */
    @Test
    @DisplayName("toString includes the key details")
    void toStringIncludesDetails() {
        String text = sampleAttendee().toString();
        assertTrue(text.contains("A1"));
        assertTrue(text.contains("Jordan Lee"));
        assertTrue(text.contains("jordan.lee@bison.howard.edu"));
    }
}
