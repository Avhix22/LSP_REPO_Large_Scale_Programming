package org.howard.edu.lsp.project.exception;

/**
 * Thrown when a registration cannot be canceled because it is already
 * canceled.
 */
public class InvalidRegistrationStateException extends EventRegistrationException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public InvalidRegistrationStateException(String message) {
        super(message);
    }
}
