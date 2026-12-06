package org.howard.edu.lsp.project;

import java.time.LocalDateTime;
import java.util.Objects;

import org.howard.edu.lsp.project.exception.InvalidRegistrationStateException;

/**
 * Records one attendee's registration for one event.
 *
 * <p>Each registration links exactly one {@link Attendee} to exactly one
 * {@link Event} and records when the registration was made and whether it is
 * still active. Registrations are created by {@link Event} on behalf of
 * {@link EventRegistrationSystem}; only classes in this package can cancel
 * them, so the capacity rules cannot be bypassed.</p>
 */
public final class Registration {

    /** The unique registration identifier. */
    private final String registrationId;
    /** The attendee who registered. */
    private final Attendee attendee;
    /** The event registered for. */
    private final Event event;
    /** When the registration was made. */
    private final LocalDateTime timestamp;
    /** Whether the registration is ACTIVE or CANCELED. */
    private RegistrationStatus status;

    /**
     * Creates an ACTIVE registration.
     *
     * @param registrationId the unique registration identifier
     * @param attendee the attendee who is registering
     * @param event the event being registered for
     * @param timestamp when the registration was made
     * @throws IllegalArgumentException if any value is null or the identifier
     *         is blank
     */
    Registration(String registrationId, Attendee attendee, Event event, LocalDateTime timestamp) {
        this.registrationId = Validation.requireText(registrationId, "registrationId");
        this.attendee = Validation.requireNonNull(attendee, "attendee");
        this.event = Validation.requireNonNull(event, "event");
        this.timestamp = Validation.requireNonNull(timestamp, "timestamp");
        this.status = RegistrationStatus.ACTIVE;
    }

    /**
     * Returns the unique registration identifier.
     *
     * @return the registration identifier
     */
    public String getRegistrationId() {
        return registrationId;
    }

    /**
     * Returns the registered attendee.
     *
     * @return the attendee
     */
    public Attendee getAttendee() {
        return attendee;
    }

    /**
     * Returns the event registered for.
     *
     * @return the event
     */
    public Event getEvent() {
        return event;
    }

    /**
     * Returns when the registration was made.
     *
     * @return the registration timestamp
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * Returns the current registration status.
     *
     * @return ACTIVE or CANCELED
     */
    public RegistrationStatus getStatus() {
        return status;
    }

    /**
     * Tells whether this registration still holds a seat at its event.
     *
     * @return true if the status is ACTIVE
     */
    public boolean isActive() {
        return status == RegistrationStatus.ACTIVE;
    }

    /**
     * Cancels the registration, which frees its seat at the event.
     *
     * @throws InvalidRegistrationStateException if it is already canceled
     */
    void cancel() {
        if (!isActive()) {
            throw new InvalidRegistrationStateException(
                    "Registration " + registrationId + " is already canceled");
        }
        status = RegistrationStatus.CANCELED;
    }

    /**
     * Compares registrations by identifier.
     *
     * @param other the object to compare with
     * @return true if {@code other} is a registration with the same identifier
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Registration)) {
            return false;
        }
        return registrationId.equals(((Registration) other).registrationId);
    }

    /**
     * Returns a hash code based on the identifier, consistent with
     * {@link #equals(Object)}.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(registrationId);
    }

    /**
     * Returns a short readable description of the registration.
     *
     * @return the identifier, attendee, event, timestamp and status
     */
    @Override
    public String toString() {
        return "Registration[" + registrationId + ", attendee=" + attendee.getAttendeeId()
                + ", event=" + event.getEventId() + ", " + timestamp + ", " + status + "]";
    }
}
