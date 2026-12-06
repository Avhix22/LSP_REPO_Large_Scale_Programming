package org.howard.edu.lsp.project.exception;

/**
 * Thrown when an attendee tries to register for an event they already hold an
 * active registration for.
 */
public class DuplicateRegistrationException extends EventRegistrationException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public DuplicateRegistrationException(String message) {
        super(message);
    }
}
