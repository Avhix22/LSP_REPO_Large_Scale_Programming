package org.howard.edu.lsp.project.exception;

/**
 * Base class for every exception the event registration system throws when an
 * operation breaks a business rule. Catching this type catches all of them.
 * It is unchecked so callers are not forced to wrap every call in try/catch.
 */
public class EventRegistrationException extends RuntimeException {

    /** Version identifier for serialization. */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message describing the problem.
     *
     * @param message a description of why the operation was rejected
     */
    public EventRegistrationException(String message) {
        super(message);
    }
}
