package org.howard.edu.lsp.project.exception;

/**
 * Thrown when an event is created with an identifier that another event
 * already uses.
 */
public class DuplicateEventException extends EventRegistrationException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public DuplicateEventException(String message) {
        super(message);
    }
}
