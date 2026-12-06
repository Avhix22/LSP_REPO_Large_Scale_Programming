package org.howard.edu.lsp.project;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * A person who may register for university events.
 *
 * <p>An attendee is identified by a unique attendee identifier. Attendees are
 * immutable: once created, their information does not change. Two attendees
 * are equal when they have the same identifier.</p>
 */
public final class Attendee {

    /** A basic email shape: text, one {@code @}, and a domain that contains a dot. */
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    /** The unique attendee identifier. */
    private final String attendeeId;
    /** The attendee's first name. */
    private final String firstName;
    /** The attendee's last name. */
    private final String lastName;
    /** The attendee's email address. */
    private final String email;

    /**
     * Creates an attendee.
     *
     * @param attendeeId the unique attendee identifier
     * @param firstName the attendee's first name
     * @param lastName the attendee's last name
     * @param email the attendee's email address
     * @throws IllegalArgumentException if any value is null or blank, or the
     *         email address is not in a valid format
     */
    public Attendee(String attendeeId, String firstName, String lastName, String email) {
        this.attendeeId = Validation.requireText(attendeeId, "attendeeId");
        this.firstName = Validation.requireText(firstName, "firstName");
        this.lastName = Validation.requireText(lastName, "lastName");
        this.email = validateEmail(email);
    }

    /**
     * Checks that an email address is present and in a basic valid format.
     *
     * @param email the email address to check
     * @return the trimmed email address
     * @throws IllegalArgumentException if the address is missing or malformed
     */
    private static String validateEmail(String email) {
        String trimmed = Validation.requireText(email, "email");
        if (!EMAIL_PATTERN.matcher(trimmed).matches()) {
            throw new IllegalArgumentException("email is not a valid email address: " + email);
        }
        return trimmed;
    }

    /**
     * Returns the unique attendee identifier.
     *
     * @return the attendee identifier
     */
    public String getAttendeeId() {
        return attendeeId;
    }

    /**
     * Returns the attendee's first name.
     *
     * @return the first name
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Returns the attendee's last name.
     *
     * @return the last name
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Returns the attendee's first and last name separated by a space.
     *
     * @return the full name
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    /**
     * Returns the attendee's email address.
     *
     * @return the email address
     */
    public String getEmail() {
        return email;
    }

    /**
     * Compares attendees by identifier.
     *
     * @param other the object to compare with
     * @return true if {@code other} is an attendee with the same identifier
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Attendee)) {
            return false;
        }
        return attendeeId.equals(((Attendee) other).attendeeId);
    }

    /**
     * Returns a hash code based on the identifier, consistent with
     * {@link #equals(Object)}.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(attendeeId);
    }

    /**
     * Returns a short readable description of the attendee.
     *
     * @return the identifier, full name and email address
     */
    @Override
    public String toString() {
        return "Attendee[" + attendeeId + ", " + getFullName() + ", " + email + "]";
    }
}
