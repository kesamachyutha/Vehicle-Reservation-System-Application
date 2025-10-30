package com.vrs.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {

    // ✅ Positive Test Cases

    @Test
    void testValidVehicleInitialization() {
        Vehicle vehicle = new Vehicle();
        vehicle.setId(1L);
        vehicle.setVehicleNumber("AP16AB1234");
        vehicle.setVehicleType("SUV");
        vehicle.setInsuranceType("Comprehensive");
        vehicle.setInsuranceExpiryDate(LocalDate.of(2025, 12, 31));
        vehicle.setLastServicedDate(LocalDate.of(2025, 6, 15));
        vehicle.setServiceDueDate(LocalDate.of(2025, 12, 15));

        assertEquals(1L, vehicle.getId());
        assertEquals("AP16AB1234", vehicle.getVehicleNumber());
        assertEquals("SUV", vehicle.getVehicleType());
        assertEquals("Comprehensive", vehicle.getInsuranceType());
        assertEquals(LocalDate.of(2025, 12, 31), vehicle.getInsuranceExpiryDate());
        assertEquals(LocalDate.of(2025, 6, 15), vehicle.getLastServicedDate());
        assertEquals(LocalDate.of(2025, 12, 15), vehicle.getServiceDueDate());
    }

    @Test
    void testBranchAssignment() {
        Vehicle vehicle = new Vehicle();
        Branch branch = new Branch();
        branch.setId(101L);
        branch.setName("Main Branch");

        vehicle.setBranch(branch);

        assertNotNull(vehicle.getBranch());
        assertEquals(101L, vehicle.getBranch().getId());
        assertEquals("Main Branch", vehicle.getBranch().getName());
    }

    // ❌ Negative Test Cases

    @Test
    void testNullVehicleNumber() {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleNumber(null);
        assertNull(vehicle.getVehicleNumber());
    }

    @Test
    void testEmptyVehicleType() {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleType("");
        assertEquals("", vehicle.getVehicleType());
    }

    @Test
    void testPastInsuranceExpiryDate() {
        Vehicle vehicle = new Vehicle();
        LocalDate pastDate = LocalDate.of(2020, 1, 1);
        vehicle.setInsuranceExpiryDate(pastDate);
        assertTrue(vehicle.getInsuranceExpiryDate().isBefore(LocalDate.now()));
    }

    @Test
    void testServiceDueBeforeLastServiced() {
        Vehicle vehicle = new Vehicle();
        vehicle.setLastServicedDate(LocalDate.of(2025, 7, 1));
        vehicle.setServiceDueDate(LocalDate.of(2025, 6, 1));

        assertTrue(vehicle.getServiceDueDate().isBefore(vehicle.getLastServicedDate()));
    }

    @Test
    void testNullBranchAssignment() {
        Vehicle vehicle = new Vehicle();
        vehicle.setBranch(null);
        assertNull(vehicle.getBranch());
    }
}
