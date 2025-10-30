package com.vrs.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidUserDataExceptionTest {

    // Positive Test Cases

    @Test
    void testMessageConstructor() {
        String message = "Invalid user data";
        InvalidUserDataException exception = new InvalidUserDataException(message);
        assertEquals(message, exception.getMessage(), "Message should match the input");
    }

    @Test
    void testThrowAndCatchException() {
        String message = "User email format is incorrect";
        try {
            throw new InvalidUserDataException(message);
        } catch (InvalidUserDataException e) {
            assertEquals(message, e.getMessage(), "Caught exception message should match");
        }
    }

    // Negative Test Cases

    @Test
    void testNullMessage() {
        InvalidUserDataException exception = new InvalidUserDataException(null);
        assertNull(exception.getMessage(), "Message should be null when passed as null");
    }

    @Test
    void testEmptyMessage() {
        InvalidUserDataException exception = new InvalidUserDataException("");
        assertEquals("", exception.getMessage(), "Message should be empty string");
    }

    @Test
    void testExceptionType() {
        InvalidUserDataException exception = new InvalidUserDataException("Test");
        assertTrue(exception instanceof RuntimeException, "Should be a subtype of RuntimeException");
    }
}
