package com.vrs.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IllegalExceptionTest {

    // Positive Test Cases

    @Test
    void testMessageConstructor() {
        String message = "Illegal operation detected";
        IllegalException exception = new IllegalException(message);
        assertEquals(message, exception.getMessage(), "Message should match the input");
    }

    @Test
    void testThrowAndCatchException() {
        String message = "Unauthorized access";
        try {
            throw new IllegalException(message);
        } catch (IllegalException e) {
            assertEquals(message, e.getMessage(), "Caught exception message should match");
        }
    }

    // Negative Test Cases

    @Test
    void testNullMessage() {
        IllegalException exception = new IllegalException(null);
        assertNull(exception.getMessage(), "Message should be null when passed as null");
    }

    @Test
    void testEmptyMessage() {
        IllegalException exception = new IllegalException("");
        assertEquals("", exception.getMessage(), "Message should be empty string");
    }

    @Test
    void testExceptionType() {
        IllegalException exception = new IllegalException("Test");
        assertTrue(exception instanceof RuntimeException, "Should be a subtype of RuntimeException");
    }
}
