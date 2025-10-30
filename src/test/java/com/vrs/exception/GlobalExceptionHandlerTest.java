package com.vrs.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

public class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    public void testHandleGenericException() {
        Exception ex = new Exception("Something went wrong");
        ResponseEntity<String> response = handler.handleException(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertTrue(response.getBody().contains("Something went wrong"));
    }

    @Test
    public void testHandleVehicleNotFoundException() {
        VehicleNotFoundException ex = new VehicleNotFoundException("Vehicle not found");
        ResponseEntity<String> response = handler.handleVehicleNotFound(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Vehicle not found", response.getBody());
    }

    @Test
    public void testHandleSparePartNotFoundException() {
        SparePartNotFoundException ex = new SparePartNotFoundException("Spare part error");
        ResponseEntity<String> response = handler.handleSparePartCreation(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Spare part error", response.getBody());
    }

    @Test
    public void testHandleVehicleSearchException() {
        VehicleSearchException ex = new VehicleSearchException("Search failed");
        ResponseEntity<String> response = handler.handleVehicleSearchException(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Search failed", response.getBody());
    }

    @Test
    public void testHandleInvalidUserDataException() {
        InvalidUserDataException ex = new InvalidUserDataException("Invalid user data");
        ResponseEntity<String> response = handler.handleInvalidUserData(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid user data", response.getBody());
    }

    @Test
    public void testHandleInvalidVehicleDataException() {
        InvalidVehicleDataException ex = new InvalidVehicleDataException("Invalid vehicle data");
        ResponseEntity<String> response = handler.handleInvalidVehicleData(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Invalid vehicle data", response.getBody());
    }
}
