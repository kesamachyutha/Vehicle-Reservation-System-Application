package com.vrs.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidVehicleDataExceptionTest {

    // Positive Test Cases

    @Test
    void testMessageConstructor() {
        String message = "Invalid vehicle data";
        InvalidVehicleDataException exception = new InvalidVehicleDataException(message);
        assertEquals(message, exception.getMessage(), "Message should match the input");
    }

    @Test
    void testThrowAndCatchException() {
        String message = "Vehicle registration number is missing";
        try {
            throw new InvalidVehicleDataException(message);
        } catch (InvalidVehicleDataException e) {
            assertEquals(message, e.getMessage(), "Caught exception message should match");
        }
    }

    // Negative Test Cases

    @Test
    void testNullMessage() {
        InvalidVehicleDataException exception = new InvalidVehicleDataException(null);
        assertNull(exception.getMessage(), "Message should be null when passed as null");
    }

    @Test
    void testEmptyMessage() {
        InvalidVehicleDataException exception = new InvalidVehicleDataException("");
        assertEquals("", exception.getMessage(), "Message should be empty string");
    }

    @Test
    void testExceptionType() {
        InvalidVehicleDataException exception = new InvalidVehicleDataException("Test");
        assertTrue(exception instanceof RuntimeException, "Should be a subtype of RuntimeException");
    }
}
