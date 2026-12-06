package org.howard.edu.lsp.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;

import org.howard.edu.lsp.project.exception.AttendeeNotFoundException;
import org.howard.edu.lsp.project.exception.DuplicateAttendeeException;
import org.howard.edu.lsp.project.exception.DuplicateEventException;
import org.howard.edu.lsp.project.exception.DuplicateRegistrationException;
import org.howard.edu.lsp.project.exception.EventCapacityExceededException;
import org.howard.edu.lsp.project.exception.EventNotFoundException;
import org.howard.edu.lsp.project.exception.EventNotOpenException;
import org.howard.edu.lsp.project.exception.EventRegistrationException;
import org.howard.edu.lsp.project.exception.InvalidEventStateException;
import org.howard.edu.lsp.project.exception.InvalidEventUpdateException;
import org.howard.edu.lsp.project.exception.InvalidRegistrationStateException;
import org.howard.edu.lsp.project.exception.RegistrationNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

/**
 * JUnit 5 tests confirming that every custom exception keeps its message and
 * belongs to the {@link EventRegistrationException} family, so callers can
 * catch all business rule violations with one type.
 */
@DisplayName("Custom exceptions")
class ExceptionHierarchyTest {

    /**
     * Creates the test class; JUnit calls this before each test.
     */
    ExceptionHierarchyTest() {
    }

    /**
     * Supplies one instance of every custom exception.
     *
     * @return a stream of exceptions, each built with the message "boom"
     */
    static Stream<EventRegistrationException> allExceptions() {
        return Stream.of(
                new EventRegistrationException("boom"),
                new DuplicateEventException("boom"),
                new DuplicateAttendeeException("boom"),
                new EventNotFoundException("boom"),
                new AttendeeNotFoundException("boom"),
                new RegistrationNotFoundException("boom"),
                new DuplicateRegistrationException("boom"),
                new EventNotOpenException("boom"),
                new EventCapacityExceededException("boom"),
                new InvalidEventStateException("boom"),
                new InvalidEventUpdateException("boom"),
                new InvalidRegistrationStateException("boom"));
    }

    /**
     * Each exception keeps its message and is an unchecked
     * {@link EventRegistrationException}.
     *
     * @param exception the exception under test
     */
    @ParameterizedTest
    @MethodSource("allExceptions")
    @DisplayName("keeps its message and extends EventRegistrationException")
    void keepsMessageAndHierarchy(EventRegistrationException exception) {
        assertEquals("boom", exception.getMessage());
        assertTrue(exception instanceof RuntimeException);
    }
}
