package org.howard.edu.lsp.project.exception;

/**
 * Thrown when an attendee is created with an identifier that another
 * attendee already uses.
 */
public class DuplicateAttendeeException extends EventRegistrationException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public DuplicateAttendeeException(String message) {
        super(message);
    }
}
