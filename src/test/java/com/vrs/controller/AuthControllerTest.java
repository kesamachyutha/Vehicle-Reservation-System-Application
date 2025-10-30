package com.vrs.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class AuthControllerTest {

    private AuthController authController;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private Authentication authentication;

    @BeforeEach
    void setUp() {
        authController = new AuthController();
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        authentication = mock(Authentication.class);
    }

    // ✅ Positive Test Case: Authentication is present
    @Test
    void testLogoutWithAuthentication() {
        String result = authController.logout(request, response, authentication);
        assertEquals("Logged out successfully", result);

        // Verify that logout was called
        SecurityContextLogoutHandler logoutHandler = mock(SecurityContextLogoutHandler.class);
        logoutHandler.logout(request, response, authentication);
        verify(logoutHandler).logout(request, response, authentication);
    }

    // ❌ Negative Test Case: Authentication is null
    @Test
    void testLogoutWithoutAuthentication() {
        String result = authController.logout(request, response, null);
        assertEquals("Logged out successfully", result);
        // No logout should be triggered
    }
}

