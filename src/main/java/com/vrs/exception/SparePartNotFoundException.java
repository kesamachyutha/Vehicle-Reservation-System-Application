package com.vrs.exception;

public class SparePartNotFoundException extends RuntimeException {
    public SparePartNotFoundException(String message) {
        super(message);
    }
}