package org.howard.edu.lsp.project;

/**
 * Argument checks shared by the classes in this package. Invalid arguments
 * (missing or blank values, a non-positive capacity) are programming errors, so
 * they are reported with {@link IllegalArgumentException}. Business rule
 * violations use the custom exceptions in the {@code exception} package.
 */
final class Validation {

    /**
     * Prevents instances: this class only holds static helper methods.
     */
    private Validation() {
    }

    /**
     * Checks that a text value is present and not blank.
     *
     * @param value the value to check
     * @param fieldName the field's name, used in the error message
     * @return the value with leading and trailing spaces removed
     * @throws IllegalArgumentException if the value is null or blank
     */
    static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be null or blank");
        }
        return value.trim();
    }

    /**
     * Checks that a value is not null.
     *
     * @param <T> the value's type
     * @param value the value to check
     * @param fieldName the field's name, used in the error message
     * @return the same value
     * @throws IllegalArgumentException if the value is null
     */
    static <T> T requireNonNull(T value, String fieldName) {
        if (value == null) {
            throw new IllegalArgumentException(fieldName + " must not be null");
        }
        return value;
    }
}
