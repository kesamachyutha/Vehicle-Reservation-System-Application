package com.vrs.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VehicleSearchExceptionTest {

    // ✅ Positive Test Case: Valid message
    @Test
    void testExceptionMessage() {
        String errorMessage = "Vehicle not found";
        VehicleSearchException exception = new VehicleSearchException(errorMessage);

        assertEquals(errorMessage, exception.getMessage());
    }

    // ❌ Negative Test Case: Null message
    @Test
    void testExceptionWithNullMessage() {
        VehicleSearchException exception = new VehicleSearchException(null);

        assertNull(exception.getMessage());
    }

    // ❌ Negative Test Case: Empty message
    @Test
    void testExceptionWithEmptyMessage() {
        VehicleSearchException exception = new VehicleSearchException("");

        assertEquals("", exception.getMessage());
    }

    // ✅ Positive Test Case: Exception thrown and caught
    @Test
    void testExceptionThrown() {
        String errorMessage = "Vehicle search failed";
        Exception exception = assertThrows(VehicleSearchException.class, () -> {
            throw new VehicleSearchException(errorMessage);
        });

        assertEquals(errorMessage, exception.getMessage());
    }
}
