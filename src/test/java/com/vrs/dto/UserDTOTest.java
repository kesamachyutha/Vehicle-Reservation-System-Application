package com.vrs.dto;

import jakarta.validation.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class UserDTOTest {

    private Validator validator;

    @BeforeEach
    public void setup() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    private UserDTO createValidUser() {
        UserDTO user = new UserDTO();
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setAge(25);
        user.setGender("Male");
        user.setEmployeeId("EMP123");
        user.setEmail("john.doe@example.com");
        user.setPassword("secure123");
        user.setBranchId(1L);
        return user;
    }

//    @Test
//    public void testValidUser() {
//        UserDTO user = createValidUser();
//
//        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
//        assertTrue(violations.isEmpty());
//    }

    @Test
    public void testBlankFirstName() {
        UserDTO user = createValidUser();
        user.setFirstName("");
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testBlankLastName() {
        UserDTO user = createValidUser();
        user.setLastName("");
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testAgeTooYoung() {
        UserDTO user = createValidUser();
        user.setAge(17);
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testAgeTooOld() {
        UserDTO user = createValidUser();
        user.setAge(101);
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testBlankGender() {
        UserDTO user = createValidUser();
        user.setGender("");
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testBlankEmployeeId() {
        UserDTO user = createValidUser();
        user.setEmployeeId("");
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testInvalidEmail() {
        UserDTO user = createValidUser();
        user.setEmail("invalid-email");
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testShortPassword() {
        UserDTO user = createValidUser();
        user.setPassword("123");
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testNullBranchId() {
        UserDTO user = createValidUser();
        user.setBranchId(null);
        Set<ConstraintViolation<UserDTO>> violations = validator.validate(user);
        assertFalse(violations.isEmpty());
    }
}

