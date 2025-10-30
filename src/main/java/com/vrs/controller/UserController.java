package com.vrs.controller;

import com.vrs.dto.UserDTO;
import com.vrs.model.User;
import com.vrs.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping(value = "/register")
    @Operation(summary = "Register User")
    public String registerUser(@RequestBody UserDTO userDTO) {
        return userService.registerUser(userDTO);
    }

    @PostMapping("/login")
    @Operation(summary = "User Login")
    public String login(@RequestParam ("employee_id") String employeeId, @RequestParam ("password") String password) {
        return userService.login(employeeId, password);
    }
}
