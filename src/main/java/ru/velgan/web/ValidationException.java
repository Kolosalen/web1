package ru.velgan.web;

public class ValidationException extends Exception {
    public ValidationException(String msg) {
        super(msg);
    }
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
