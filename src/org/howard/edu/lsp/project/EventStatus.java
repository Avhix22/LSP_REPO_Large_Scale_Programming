package org.howard.edu.lsp.project;

/**
 * The status of an {@link Event}.
 *
 * <p>Only an OPEN event accepts new registrations. An OPEN event can be closed
 * or canceled, and a CLOSED event can still be canceled. CANCELED is final.</p>
 */
public enum EventStatus {

    /** The event accepts new registrations. */
    OPEN,

    /** The event no longer accepts new registrations. */
    CLOSED,

    /** The event will not take place. */
    CANCELED
}
