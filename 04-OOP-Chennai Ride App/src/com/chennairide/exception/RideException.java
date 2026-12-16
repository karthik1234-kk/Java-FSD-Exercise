package com.chennairide.exception;

/** Base class for all ride-related errors (Inheritance). */
public class RideException extends RuntimeException {
    public RideException(String message) {
        super(message);
    }
}
