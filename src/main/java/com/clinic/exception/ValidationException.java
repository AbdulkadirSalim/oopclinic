package com.clinic.exception;

/**
 * Custom exception for validation errors.
 * Demonstrates: Exception handling
 */
public class ValidationException extends Exception {
    private String fieldName;

    public ValidationException(String message) {
        super(message);
    }

    public ValidationException(String message, String fieldName) {
        super(message);
        this.fieldName = fieldName;
    }

    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }

    public ValidationException(String message, String fieldName, Throwable cause) {
        super(message, cause);
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }

    @Override
    public String toString() {
        if (fieldName != null) {
            return "ValidationException: " + getMessage() + " [Field: " + fieldName + "]";
        }
        return "ValidationException: " + getMessage();
    }
}