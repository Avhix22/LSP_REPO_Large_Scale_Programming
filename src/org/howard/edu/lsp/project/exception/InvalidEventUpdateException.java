package org.howard.edu.lsp.project.exception;

/**
 * Thrown when an event's information cannot be modified: the event date has
 * already been reached, the event is canceled, or the new capacity is lower than
 * the number of attendees already registered.
 */
public class InvalidEventUpdateException extends EventRegistrationException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public InvalidEventUpdateException(String message) {
        super(message);
    }
}
