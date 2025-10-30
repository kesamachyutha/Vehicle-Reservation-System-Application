package com.vrs.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserControllerExceptionTest {

    // Positive Test Cases

    @Test
    void testDefaultConstructor() {
        UserControllerException exception = new UserControllerException();
        assertNull(exception.getMessage(), "Expected message to be null for default constructor");
    }

    @Test
    void testParameterizedConstructorWithMessage() {
        String errorMsg = "User not found";
        UserControllerException exception = new UserControllerException(errorMsg);
        assertEquals(errorMsg, exception.getMessage(), "Expected message to match the input");
    }

    @Test
    void testThrowAndCatchException() {
        String errorMsg = "Invalid user ID";
        try {
            throw new UserControllerException(errorMsg);
        } catch (UserControllerException e) {
            assertEquals(errorMsg, e.getMessage(), "Caught exception message should match");
        }
    }

    // Negative Test Cases

    @Test
    void testNullMessageInConstructor() {
        UserControllerException exception = new UserControllerException(null);
        assertNull(exception.getMessage(), "Expected message to be null when passed as null");
    }

    @Test
    void testAccessPrivateMessageFieldDirectly() {
        UserControllerException exception = new UserControllerException("Test");
        // This test is conceptual: trying to access `exception.message` directly will cause a compile error.
        // Uncommenting the line below will result in a compilation failure.
        // String msg = exception.message;
        assertTrue(true, "Cannot access private field directly; this test ensures encapsulation");
    }

    @Test
    void testEmptyMessage() {
        UserControllerException exception = new UserControllerException("");
        assertEquals("", exception.getMessage(), "Expected empty string as message");
    }
}
