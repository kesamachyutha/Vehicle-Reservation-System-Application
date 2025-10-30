package com.vrs.dto;

import jakarta.validation.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class BranchDTOTest {

    private Validator validator;

    @BeforeEach
    public void setup() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testValidBranchDTO() {
        BranchDTO dto = new BranchDTO();
        dto.setName("Main Branch");
        dto.setLocation("Vijayawada");

        Set<ConstraintViolation<BranchDTO>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    public void testBlankName() {
        BranchDTO dto = new BranchDTO();
        dto.setName("");
        dto.setLocation("Vijayawada");

        Set<ConstraintViolation<BranchDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testBlankLocation() {
        BranchDTO dto = new BranchDTO();
        dto.setName("Main Branch");
        dto.setLocation("");

        Set<ConstraintViolation<BranchDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testNullName() {
        BranchDTO dto = new BranchDTO();
        dto.setName(null);
        dto.setLocation("Vijayawada");

        Set<ConstraintViolation<BranchDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testNullLocation() {
        BranchDTO dto = new BranchDTO();
        dto.setName("Main Branch");
        dto.setLocation(null);

        Set<ConstraintViolation<BranchDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testGetterSetter() {
        BranchDTO dto = new BranchDTO();
        dto.setName("Branch A");
        dto.setLocation("Hyderabad");

        assertEquals("Branch A", dto.getName());
        assertEquals("Hyderabad", dto.getLocation());
    }
}
