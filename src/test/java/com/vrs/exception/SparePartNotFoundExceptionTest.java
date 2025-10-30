package com.vrs.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SparePartNotFoundExceptionTest {

    // Positive Test Cases

    @Test
    void testExceptionMessageIsSetCorrectly() {
        String message = "Spare part not found";
        SparePartNotFoundException exception = new SparePartNotFoundException(message);
        assertEquals(message, exception.getMessage(), "Exception message should match the input");
    }

    @Test
    void testExceptionCanBeThrownAndCaught() {
        String message = "Missing spare part";
        try {
            throw new SparePartNotFoundException(message);
        } catch (SparePartNotFoundException e) {
            assertEquals(message, e.getMessage(), "Caught exception message should match");
        }
    }

    // Negative Test Cases

    @Test
    void testNullMessage() {
        SparePartNotFoundException exception = new SparePartNotFoundException(null);
        assertNull(exception.getMessage(), "Message should be null when passed as null");
    }

    @Test
    void testEmptyMessage() {
        SparePartNotFoundException exception = new SparePartNotFoundException("");
        assertEquals("", exception.getMessage(), "Message should be empty string when passed as empty");
    }

    @Test
    void testExceptionType() {
        SparePartNotFoundException exception = new SparePartNotFoundException("Test");
        assertTrue(exception instanceof RuntimeException, "Exception should be a subtype of RuntimeException");
    }
}
