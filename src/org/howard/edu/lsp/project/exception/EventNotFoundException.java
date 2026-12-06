package org.howard.edu.lsp.project.exception;

/**
 * Thrown when no event exists with the requested identifier.
 */
public class EventNotFoundException extends EventRegistrationException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public EventNotFoundException(String message) {
        super(message);
    }
}
