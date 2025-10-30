package com.vrs.exception;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import com.vrs.exception.*;

public class ExceptionTests {

    @Test
    void testCustomExceptionWithMessage() {
        String message = "Custom error";
        CustomException ex = new CustomException(message);
        assertEquals(message, ex.getMessage());
    }

    @Test
    void testCustomExceptionWithErrorCode() {
        String message = "Custom error";
        String errorCode = "ERR123";
        CustomException ex = new CustomException(message, errorCode);
        assertEquals(message, ex.getMessage());
        assertEquals(errorCode, ex.getErrorCode());
    }

    @Test
    void testIllegalException() {
        String message = "Illegal operation";
        IllegalException ex = new IllegalException(message);
        assertEquals(message, ex.getMessage());
    }

    @Test
    void testInvalidUserDataException() {
        String message = "Invalid user data";
        InvalidUserDataException ex = new InvalidUserDataException(message);
        assertEquals(message, ex.getMessage());
    }

    @Test
    void testInvalidVehicleDataException() {
        String message = "Invalid vehicle data";
        InvalidVehicleDataException ex = new InvalidVehicleDataException(message);
        assertEquals(message, ex.getMessage());
    }

    @Test
    void testSparePartNotFoundException() {
        String message = "Spare part not found";
        SparePartNotFoundException ex = new SparePartNotFoundException(message);
        assertEquals(message, ex.getMessage());
    }

    @Test
    void testNotificationServiceExceptionWithMessage() {
        String message = "Notification error";
        NotificationServiceException ex = new NotificationServiceException(message);
        assertEquals(message, ex.getMessage());
    }

    @Test
    void testNotificationServiceExceptionWithCause() {
        String message = "Notification error";
        Throwable cause = new RuntimeException("Cause");
        NotificationServiceException ex = new NotificationServiceException(message, cause);
        assertEquals(message, ex.getMessage());
        assertEquals(cause, ex.getCause());
    }

    @Test
    void testUserControllerExceptionWithMessage() {
        String message = "User controller error";
        UserControllerException ex = new UserControllerException(message);
        assertEquals(message, ex.getMessage());
    }

    @Test
    void testVehicleNotFoundException() {
        String message = "Vehicle not found";
        VehicleNotFoundException ex = new VehicleNotFoundException(message);
        assertEquals(message, ex.getMessage());
    }

    @Test
    void testVehicleSearchException() {
        String message = "Vehicle search failed";
        VehicleSearchException ex = new VehicleSearchException(message);
        assertEquals(message, ex.getMessage());
    }
}
