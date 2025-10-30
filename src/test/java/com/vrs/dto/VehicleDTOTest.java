package com.vrs.dto;

import jakarta.validation.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleDTOTest {

    private Validator validator;

    @BeforeEach
    public void setup() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    public void testValidVehicleDTO() {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber("AP16AB1234");
        dto.setVehicleType("SUV");
        dto.setBranchId(101L);
        dto.setInsuranceType("Comprehensive");
        dto.setInsuranceExpiryDate(LocalDate.now().plusDays(10));
        dto.setLastServicedDate(LocalDate.now().minusDays(10));
        dto.setServiceDueDate(LocalDate.now().plusDays(5));

        Set<ConstraintViolation<VehicleDTO>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }

    @Test
    public void testBlankVehicleNumber() {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber("");
        dto.setVehicleType("SUV");
        dto.setBranchId(101L);
        dto.setInsuranceType("Comprehensive");
        dto.setInsuranceExpiryDate(LocalDate.now().plusDays(10));
        dto.setLastServicedDate(LocalDate.now().minusDays(10));
        dto.setServiceDueDate(LocalDate.now().plusDays(5));

        Set<ConstraintViolation<VehicleDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testBlankVehicleType() {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber("AP16AB1234");
        dto.setVehicleType("");
        dto.setBranchId(101L);
        dto.setInsuranceType("Comprehensive");
        dto.setInsuranceExpiryDate(LocalDate.now().plusDays(10));
        dto.setLastServicedDate(LocalDate.now().minusDays(10));
        dto.setServiceDueDate(LocalDate.now().plusDays(5));

        Set<ConstraintViolation<VehicleDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testNullBranchId() {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber("AP16AB1234");
        dto.setVehicleType("SUV");
        dto.setBranchId(null);
        dto.setInsuranceType("Comprehensive");
        dto.setInsuranceExpiryDate(LocalDate.now().plusDays(10));
        dto.setLastServicedDate(LocalDate.now().minusDays(10));
        dto.setServiceDueDate(LocalDate.now().plusDays(5));

        Set<ConstraintViolation<VehicleDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testBlankInsuranceType() {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber("AP16AB1234");
        dto.setVehicleType("SUV");
        dto.setBranchId(101L);
        dto.setInsuranceType("");
        dto.setInsuranceExpiryDate(LocalDate.now().plusDays(10));
        dto.setLastServicedDate(LocalDate.now().minusDays(10));
        dto.setServiceDueDate(LocalDate.now().plusDays(5));

        Set<ConstraintViolation<VehicleDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testPastInsuranceExpiryDate() {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber("AP16AB1234");
        dto.setVehicleType("SUV");
        dto.setBranchId(101L);
        dto.setInsuranceType("Comprehensive");
        dto.setInsuranceExpiryDate(LocalDate.now().minusDays(1));
        dto.setLastServicedDate(LocalDate.now().minusDays(10));
        dto.setServiceDueDate(LocalDate.now().plusDays(5));

        Set<ConstraintViolation<VehicleDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testFutureLastServicedDate() {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber("AP16AB1234");
        dto.setVehicleType("SUV");
        dto.setBranchId(101L);
        dto.setInsuranceType("Comprehensive");
        dto.setInsuranceExpiryDate(LocalDate.now().plusDays(10));
        dto.setLastServicedDate(LocalDate.now().plusDays(1));
        dto.setServiceDueDate(LocalDate.now().plusDays(5));

        Set<ConstraintViolation<VehicleDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testPastServiceDueDate() {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber("AP16AB1234");
        dto.setVehicleType("SUV");
        dto.setBranchId(101L);
        dto.setInsuranceType("Comprehensive");
        dto.setInsuranceExpiryDate(LocalDate.now().plusDays(10));
        dto.setLastServicedDate(LocalDate.now().minusDays(10));
        dto.setServiceDueDate(LocalDate.now().minusDays(1));

        Set<ConstraintViolation<VehicleDTO>> violations = validator.validate(dto);
        assertFalse(violations.isEmpty());
    }

    @Test
    public void testBoundaryDates() {
        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber("AP16AB1234");
        dto.setVehicleType("SUV");
        dto.setBranchId(101L);
        dto.setInsuranceType("Comprehensive");
        dto.setInsuranceExpiryDate(LocalDate.now());
        dto.setLastServicedDate(LocalDate.now());
        dto.setServiceDueDate(LocalDate.now());

        Set<ConstraintViolation<VehicleDTO>> violations = validator.validate(dto);
        assertTrue(violations.isEmpty());
    }
}

