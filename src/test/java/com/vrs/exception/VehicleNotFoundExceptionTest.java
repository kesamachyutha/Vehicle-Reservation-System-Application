package com.vrs.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VehicleNotFoundExceptionTest {

    // ✅ Positive Test Cases

    @Test
    void testExceptionMessage() {
        String message = "Vehicle not found";
        VehicleNotFoundException exception = new VehicleNotFoundException(message);
        assertEquals(message, exception.getMessage(), "Exception message should match the input");
    }

    @Test
    void testExceptionIsRuntimeException() {
        VehicleNotFoundException exception = new VehicleNotFoundException("Test");
        assertTrue(exception instanceof RuntimeException, "Should be instance of RuntimeException");
    }

    @Test
    void testThrowAndCatchException() {
        String message = "Vehicle missing";
        try {
            throw new VehicleNotFoundException(message);
        } catch (VehicleNotFoundException e) {
            assertEquals(message, e.getMessage(), "Caught exception should have correct message");
        }
    }

    // ❌ Negative Test Cases

    @Test
    void testNullMessage() {
        VehicleNotFoundException exception = new VehicleNotFoundException(null);
        assertNull(exception.getMessage(), "Message should be null if passed as null");
    }

    @Test
    void testEmptyMessage() {
        VehicleNotFoundException exception = new VehicleNotFoundException("");
        assertEquals("", exception.getMessage(), "Message should be empty if passed as empty string");
    }

    @Test
    void testExceptionNotInstanceOfCheckedException() {
        VehicleNotFoundException exception = new VehicleNotFoundException("Test");
        assertFalse(exception instanceof Exception && !(exception instanceof RuntimeException),
                "VehicleNotFoundException should not be a checked exception");
    }

    @Test
    void testExceptionMessageNotDefault() {
        VehicleNotFoundException exception = new VehicleNotFoundException("Custom error");
        assertNotEquals("Exception", exception.getMessage(), "Message should not be default Exception message");
    }
}
