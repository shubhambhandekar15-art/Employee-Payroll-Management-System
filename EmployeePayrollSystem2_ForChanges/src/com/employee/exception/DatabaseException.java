package com.employee.exception;

/**
 * Unchecked wrapper exception for SQLExceptions surfaced from the DAO layer,
 * so upper layers (service/menu) don't need to import java.sql directly.
 */
public class DatabaseException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }

    public DatabaseException(String message) {
        super(message);
    }
}
