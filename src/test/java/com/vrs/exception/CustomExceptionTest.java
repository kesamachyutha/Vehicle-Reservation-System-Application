//package com.vrs.exception;
//
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class CustomExceptionTest {
//
//    @Test
//    public void testConstructorWithMessage() {
//        CustomException exception = new CustomException("Something went wrong");
//        assertEquals("Something went wrong", exception.getMessage());
//        assertNull(exception.getErrorCode());
//    }
//
//    @Test
//    public void testConstructorWithMessageAndErrorCode() {
//        CustomException exception = new CustomException("Invalid input", "ERR001");
//        assertEquals("Invalid input", exception.getMessage());
//        assertEquals("ERR001", exception.getErrorCode());
//    }
//
//    @Test
//    public void testExceptionIsInstanceOfRuntimeException() {
//        CustomException exception = new CustomException("Test");
//        assertTrue(exception instanceof RuntimeException);
//    }
//}
//

package com.vrs.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CustomExceptionTest {

    @Test
    public void testCustomExceptionWithMessage() {
        String message = "Test error message";
        CustomException exception = new CustomException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getErrorCode());
    }

    @Test
    public void testCustomExceptionWithMessageAndErrorCode() {
        String message = "Test error message";
        String errorCode = "ERR001";
        CustomException exception = new CustomException(message, errorCode);

        assertEquals(message, exception.getMessage());
        assertEquals(errorCode, exception.getErrorCode());
    }

    @Test
    public void testCustomExceptionWithNullMessage() {
        CustomException exception = new CustomException(null);

        assertNull(exception.getMessage());
        assertNull(exception.getErrorCode());
    }

    @Test
    public void testCustomExceptionWithNullErrorCode() {
        String message = "Error occurred";
        CustomException exception = new CustomException(message, null);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getErrorCode());
    }

    @Test
    public void testExceptionThrownAndCaught() {
        try {
            throw new CustomException("Something went wrong", "ERR500");
        } catch (CustomException ex) {
            assertEquals("Something went wrong", ex.getMessage());
            assertEquals("ERR500", ex.getErrorCode());
        }
    }
}
