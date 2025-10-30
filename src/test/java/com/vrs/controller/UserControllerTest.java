package com.vrs.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vrs.dto.UserDTO;
import com.vrs.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class UserControllerTest {

    private MockMvc mockMvc;

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    private ObjectMapper objectMapper;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
        objectMapper = new ObjectMapper();
    }

    // ✅ Positive Test: Register User
    @Test
    public void testRegisterUser() throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setEmployeeId("EMP001");
        userDTO.setPassword("password123");

        when(userService.registerUser(any(UserDTO.class))).thenReturn("User registered successfully");

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isOk())
                .andExpect(content().string("User registered successfully"));
    }

    // ✅ Positive Test: Login
    @Test
    public void testLogin() throws Exception {
        when(userService.login("EMP001", "password123")).thenReturn("Login successful");

        mockMvc.perform(post("/api/users/login")
                        .param("employee_id", "EMP001")
                        .param("password", "password123"))
                .andExpect(status().isOk())
                .andExpect(content().string("Login successful"));
    }

    // ❌ Negative Test: Register User with Missing Fields
    @Test
    public void testRegisterUserWithMissingFields() throws Exception {
        UserDTO userDTO = new UserDTO(); // Missing employeeId and password

        when(userService.registerUser(any(UserDTO.class))).thenReturn("Invalid input");

        mockMvc.perform(post("/api/users/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(userDTO)))
                .andExpect(status().isOk())
                .andExpect(content().string("Invalid input"));
    }

    // ❌ Negative Test: Login with Missing Params
    @Test
    public void testLoginWithMissingParams() throws Exception {
        mockMvc.perform(post("/api/users/login")
                        .param("employee_id", "EMP001")) // Missing password
                .andExpect(status().isBadRequest());
    }
}
