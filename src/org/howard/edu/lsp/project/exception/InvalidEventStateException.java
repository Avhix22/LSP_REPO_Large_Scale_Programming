package org.howard.edu.lsp.project.exception;

/**
 * Thrown when an event status change is not allowed from the event's current
 * status, for example closing an event that is already closed, or canceling one
 * that is already canceled.
 */
public class InvalidEventStateException extends EventRegistrationException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public InvalidEventStateException(String message) {
        super(message);
    }
}
