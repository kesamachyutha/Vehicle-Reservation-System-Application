package com.vrs.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NotificationServiceExceptionTest {

    // Positive Test Cases

    @Test
    void testMessageConstructor() {
        String message = "Notification failed";
        NotificationServiceException exception = new NotificationServiceException(message);
        assertEquals(message, exception.getMessage(), "Message should match the input");
    }

    @Test
    void testMessageAndCauseConstructor() {
        String message = "Notification error";
        Throwable cause = new RuntimeException("Underlying cause");
        NotificationServiceException exception = new NotificationServiceException(message, cause);
        assertEquals(message, exception.getMessage(), "Message should match the input");
        assertEquals(cause, exception.getCause(), "Cause should match the input throwable");
    }

    @Test
    void testThrowAndCatchMessageOnly() {
        String message = "Notification issue";
        try {
            throw new NotificationServiceException(message);
        } catch (NotificationServiceException e) {
            assertEquals(message, e.getMessage(), "Caught exception message should match");
        }
    }

    @Test
    void testThrowAndCatchWithCause() {
        String message = "Notification failure";
        Throwable cause = new IllegalArgumentException("Invalid input");
        try {
            throw new NotificationServiceException(message, cause);
        } catch (NotificationServiceException e) {
            assertEquals(message, e.getMessage(), "Caught exception message should match");
            assertEquals(cause, e.getCause(), "Caught exception cause should match");
        }
    }

    // Negative Test Cases

    @Test
    void testNullMessage() {
        NotificationServiceException exception = new NotificationServiceException(null);
        assertNull(exception.getMessage(), "Message should be null when passed as null");
    }

    @Test
    void testNullMessageAndCause() {
        NotificationServiceException exception = new NotificationServiceException(null, null);
        assertNull(exception.getMessage(), "Message should be null");
        assertNull(exception.getCause(), "Cause should be null");
    }

    @Test
    void testEmptyMessage() {
        NotificationServiceException exception = new NotificationServiceException("");
        assertEquals("", exception.getMessage(), "Message should be empty string");
    }

    @Test
    void testExceptionType() {
        NotificationServiceException exception = new NotificationServiceException("Test");
        assertTrue(exception instanceof RuntimeException, "Should be a subtype of RuntimeException");
    }
}
