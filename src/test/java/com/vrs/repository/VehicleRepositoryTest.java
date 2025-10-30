//package com.vrs.repository;
//
//import com.vrs.model.Vehicle;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
//
//import java.time.LocalDate;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@DataJpaTest
//public class VehicleRepositoryTest {
//
//    @Autowired
//    private VehicleRepository vehicleRepository;
//
//    private Vehicle testVehicle;
//
//    @BeforeEach
//    public void setup() {
//        testVehicle = new Vehicle();
//        testVehicle.setVehicleType("SUV");
//        testVehicle.setVehicleNumber("AP16AB1234");
//        testVehicle.setInsuranceExpiryDate(LocalDate.of(2025, 7, 15));
//        testVehicle.setServiceDueDate(LocalDate.of(2025, 8, 10));
//        vehicleRepository.save(testVehicle);
//    }
//
//    @Test
//    public void testFindByBranchIdAndVehicleTypeContainingIgnoreCase_Positive() {
//        List<Vehicle> result = vehicleRepository.findByBranchIdAndVehicleTypeContainingIgnoreCase(101L, "suv");
//        assertEquals(1, result.size());
//        assertEquals("SUV", result.get(0).getVehicleType());
//    }
//
//    @Test
//    public void testFindByBranchIdAndVehicleTypeContainingIgnoreCase_Negative() {
//        List<Vehicle> result = vehicleRepository.findByBranchIdAndVehicleTypeContainingIgnoreCase(999L, "Truck");
//        assertTrue(result.isEmpty());
//    }
//
//    @Test
//    public void testFindByInsuranceExpiryDateBetween_Positive() {
//        List<Vehicle> result = vehicleRepository.findByInsuranceExpiryDateBetween(
//                LocalDate.of(2025, 7, 1), LocalDate.of(2025, 7, 31));
//        assertFalse(result.isEmpty());
//    }
//
//    @Test
//    public void testFindByInsuranceExpiryDateBetween_Negative() {
//        List<Vehicle> result = vehicleRepository.findByInsuranceExpiryDateBetween(
//                LocalDate.of(1900, 1, 1), LocalDate.of(1900, 12, 31));
//        assertTrue(result.isEmpty());
//    }
//
//    @Test
//    public void testFindByServiceDueDateBetween_Positive() {
//        List<Vehicle> result = vehicleRepository.findByServiceDueDateBetween(
//                LocalDate.of(2025, 8, 1), LocalDate.of(2025, 8, 31));
//        assertFalse(result.isEmpty());
//    }
//
//    @Test
//    public void testFindByServiceDueDateBetween_Negative() {
//        List<Vehicle> result = vehicleRepository.findByServiceDueDateBetween(
//                LocalDate.of(2100, 1, 1), LocalDate.of(2100, 12, 31));
//        assertTrue(result.isEmpty());
//    }
//
//    @Test
//    public void testFindByVehicleNumber_Positive() {
//        Vehicle result = vehicleRepository.findByVehicleNumber("AP16AB1234");
//        assertNotNull(result);
//        assertEquals("AP16AB1234", result.getVehicleNumber());
//    }
//
//    @Test
//    public void testFindByVehicleNumber_Negative() {
//        Vehicle result = vehicleRepository.findByVehicleNumber("XYZ0000");
//        assertNull(result);
//    }
//}
