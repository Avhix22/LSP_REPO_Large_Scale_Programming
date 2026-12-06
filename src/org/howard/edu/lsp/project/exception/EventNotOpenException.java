package org.howard.edu.lsp.project.exception;

/**
 * Thrown when someone tries to register for an event whose status is CLOSED or
 * CANCELED.
 */
public class EventNotOpenException extends EventRegistrationException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public EventNotOpenException(String message) {
        super(message);
    }
}
