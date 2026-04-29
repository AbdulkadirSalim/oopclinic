package com.clinic.exception;

/**
 * Custom exception for database-related errors.
 * Demonstrates: Exception handling
 */
public class DatabaseException extends Exception {
    private String sqlState;

    public DatabaseException(String message) {
        super(message);
    }

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }

    public DatabaseException(String message, String sqlState) {
        super(message);
        this.sqlState = sqlState;
    }

    public DatabaseException(String message, Throwable cause, String sqlState) {
        super(message, cause);
        this.sqlState = sqlState;
    }

    public String getSqlState() {
        return sqlState;
    }

    @Override
    public String toString() {
        if (sqlState != null) {
            return "DatabaseException: " + getMessage() + " [SQL State: " + sqlState + "]";
        }
        return "DatabaseException: " + getMessage();
    }
}