package com.chennairide.exception;

public class InsufficientBalanceException extends RideException {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
