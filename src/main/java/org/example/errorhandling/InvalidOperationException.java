package org.example.errorhandling;

public class InvalidOperationException extends RuntimeException {
    private final String errorId;

    public InvalidOperationException(String message, String errorId) {
        super(message);
        this.errorId = errorId;
    }

    public String getErrorId() {
        return errorId;
    }
}
