package org.howard.edu.lsp.project.exception;

/**
 * Thrown when a registration would push an event past its maximum capacity.
 */
public class EventCapacityExceededException extends EventRegistrationException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public EventCapacityExceededException(String message) {
        super(message);
    }
}
