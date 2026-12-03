package org.mromichov.productviewer.infrastructure.exception;

public class DatabaseInitializationException extends RuntimeException {
    public DatabaseInitializationException(String message) {
        super(message);
    }
}
