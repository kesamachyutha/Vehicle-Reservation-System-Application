package com.vrs.dto;

import jakarta.validation.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class SearchCriteriaDTOTest {

    private Validator validator;

    @BeforeEach
    public void setup() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testValidSearchCriteria() {
        SearchCriteriaDTO dto = new SearchCriteriaDTO();
        dto.setBranchId(101L);
        dto.setVehicleType("SUV");
        dto.setInsuranceExpiryMonth(6);
        dto.setServiceDueMonth(12);

        Set<ConstraintViolation<SearchCriteriaDTO>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    public void testNullBranchId() {
        SearchCriteriaDTO dto = new SearchCriteriaDTO();
        dto.setBranchId(null);
        dto.setVehicleType("SUV");
        dto.setInsuranceExpiryMonth(6);
        dto.setServiceDueMonth(12);

        Set<ConstraintViolation<SearchCriteriaDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testBlankVehicleType() {
        SearchCriteriaDTO dto = new SearchCriteriaDTO();
        dto.setBranchId(101L);
        dto.setVehicleType("");
        dto.setInsuranceExpiryMonth(6);
        dto.setServiceDueMonth(12);

        Set<ConstraintViolation<SearchCriteriaDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testInsuranceExpiryMonthTooLow() {
        SearchCriteriaDTO dto = new SearchCriteriaDTO();
        dto.setBranchId(101L);
        dto.setVehicleType("SUV");
        dto.setInsuranceExpiryMonth(0);
        dto.setServiceDueMonth(12);

        Set<ConstraintViolation<SearchCriteriaDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testInsuranceExpiryMonthTooHigh() {
        SearchCriteriaDTO dto = new SearchCriteriaDTO();
        dto.setBranchId(101L);
        dto.setVehicleType("SUV");
        dto.setInsuranceExpiryMonth(13);
        dto.setServiceDueMonth(12);

        Set<ConstraintViolation<SearchCriteriaDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testServiceDueMonthTooLow() {
        SearchCriteriaDTO dto = new SearchCriteriaDTO();
        dto.setBranchId(101L);
        dto.setVehicleType("SUV");
        dto.setInsuranceExpiryMonth(6);
        dto.setServiceDueMonth(0);

        Set<ConstraintViolation<SearchCriteriaDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testServiceDueMonthTooHigh() {
        SearchCriteriaDTO dto = new SearchCriteriaDTO();
        dto.setBranchId(101L);
        dto.setVehicleType("SUV");
        dto.setInsuranceExpiryMonth(6);
        dto.setServiceDueMonth(13);

        Set<ConstraintViolation<SearchCriteriaDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testBoundaryMonths() {
        SearchCriteriaDTO dto = new SearchCriteriaDTO();
        dto.setBranchId(101L);
        dto.setVehicleType("SUV");
        dto.setInsuranceExpiryMonth(1);
        dto.setServiceDueMonth(12);

        Set<ConstraintViolation<SearchCriteriaDTO>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }
}
