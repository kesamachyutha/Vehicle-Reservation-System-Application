package com.vrs.service;

import com.vrs.dto.SearchCriteriaDTO;
import com.vrs.dto.VehicleDTO;
import com.vrs.exception.InvalidVehicleDataException;
import com.vrs.exception.VehicleNotFoundException;
import com.vrs.model.Branch;
import com.vrs.model.Vehicle;
import com.vrs.repository.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private VehicleService vehicleService;

    private VehicleDTO sampleDTO;

    @BeforeEach
    void setUp() {
        sampleDTO = new VehicleDTO();
        sampleDTO.setVehicleNumber("ABC123");
        sampleDTO.setVehicleType("SUV");
        sampleDTO.setBranchId(1L);
        sampleDTO.setInsuranceType("Comprehensive");
        sampleDTO.setInsuranceExpiryDate(LocalDate.now().plusMonths(1));
        sampleDTO.setLastServicedDate(LocalDate.now().minusMonths(1));
        sampleDTO.setServiceDueDate(LocalDate.now().plusMonths(1));
    }

    @Test
    void testCreateOrUpdateVehicle_success_create() {
        when(vehicleRepository.findByVehicleNumber("ABC123")).thenReturn(null);

        String result = vehicleService.createOrUpdateVehicle(sampleDTO);
        assertEquals("Vehicle details saved successfully", result);
        verify(vehicleRepository).save(any(Vehicle.class));
    }

    @Test
    void testCreateOrUpdateVehicle_success_update() {
        Vehicle existingVehicle = new Vehicle();
        existingVehicle.setVehicleNumber("ABC123");

        when(vehicleRepository.findByVehicleNumber("ABC123")).thenReturn(existingVehicle);

        String result = vehicleService.createOrUpdateVehicle(sampleDTO);
        assertEquals("Vehicle details saved successfully", result);
        verify(vehicleRepository).save(any(Vehicle.class));
    }

    @Test
    void testCreateOrUpdateVehicle_missingFields() {
        VehicleDTO dto = new VehicleDTO(); // missing mandatory fields

        InvalidVehicleDataException ex = assertThrows(InvalidVehicleDataException.class, () -> vehicleService.createOrUpdateVehicle(dto));
        assertEquals("Please update the highlighted mandatory field(s).", ex.getMessage());
    }

    @Test
    void testGetVehicleByNumber_success() {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleNumber("ABC123");
        vehicle.setVehicleType("SUV");
        vehicle.setInsuranceType("Comprehensive");
        vehicle.setInsuranceExpiryDate(LocalDate.now().plusMonths(1));
        vehicle.setLastServicedDate(LocalDate.now().minusMonths(1));
        vehicle.setServiceDueDate(LocalDate.now().plusMonths(1));
        Branch branch = new Branch();
        branch.setId(1L);
        vehicle.setBranch(branch);

        when(vehicleRepository.findByVehicleNumber("ABC123")).thenReturn(vehicle);

        VehicleDTO dto = vehicleService.getVehicleByNumber("ABC123");
        assertEquals("ABC123", dto.getVehicleNumber());
        assertEquals("SUV", dto.getVehicleType());
    }

    @Test
    void testGetVehicleByNumber_notFound() {
        when(vehicleRepository.findByVehicleNumber("XYZ999")).thenReturn(null);

        VehicleNotFoundException ex = assertThrows(VehicleNotFoundException.class, () -> vehicleService.getVehicleByNumber("XYZ999"));
        assertEquals("Vehicle with number XYZ999 not found.", ex.getMessage());
    }

    @Test
    void testSearchVehicles_withMatchingCriteria() {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleNumber("ABC123");
        vehicle.setVehicleType("SUV");
        vehicle.setInsuranceExpiryDate(LocalDate.of(2025, 7, 30));
        vehicle.setServiceDueDate(LocalDate.of(2025, 7, 25));
        Branch branch = new Branch();
        branch.setId(1L);
        vehicle.setBranch(branch);

        SearchCriteriaDTO criteria = new SearchCriteriaDTO();
        criteria.setBranchId(1L);
        criteria.setVehicleType("SUV");
        criteria.setInsuranceExpiryMonth(7);
        criteria.setServiceDueMonth(7);

        when(vehicleRepository.findByBranchIdAndVehicleTypeContainingIgnoreCase(1L, "SUV"))
                .thenReturn(List.of(vehicle));

        List<VehicleDTO> result = vehicleService.searchVehicles(criteria);
        assertEquals(1, result.size());
        assertEquals("ABC123", result.get(0).getVehicleNumber());
    }

    @Test
    void testAddVehicle_success() {
        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleNumber("NEW123");

        when(vehicleRepository.save(vehicle)).thenReturn(vehicle);

        Vehicle result = vehicleService.addVehicle(vehicle);
        assertEquals("NEW123", result.getVehicleNumber());
    }

    @Test
    void testGetAllVehicles() {
        when(vehicleRepository.findAll()).thenReturn(List.of(new Vehicle(), new Vehicle()));

        List<Vehicle> result = vehicleService.getAllVehicles();
        assertEquals(2, result.size());
    }

    @Test
    void testGetVehicleById_success() {
        Vehicle vehicle = new Vehicle();
        vehicle.setId(1L);

        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));

        Vehicle result = vehicleService.getVehicleById(1L);
        assertEquals(1L, result.getId());
    }

    @Test
    void testGetVehicleById_notFound() {
        when(vehicleRepository.findById(1L)).thenReturn(Optional.empty());

        VehicleNotFoundException ex = assertThrows(VehicleNotFoundException.class, () -> vehicleService.getVehicleById(1L));
        assertEquals("Vehicle not found with ID: 1", ex.getMessage());
    }

    @Test
    void testUpdateVehicle_success() {
        Vehicle existingVehicle = new Vehicle();
        existingVehicle.setId(1L);

        Vehicle updatedVehicle = new Vehicle();
        updatedVehicle.setVehicleNumber("UPD123");
        updatedVehicle.setVehicleType("Truck");
        updatedVehicle.setBranch(new Branch());

        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(existingVehicle));
        when(vehicleRepository.save(any(Vehicle.class))).thenReturn(updatedVehicle);

        Vehicle result = vehicleService.updateVehicle(1L, updatedVehicle);
        assertEquals("UPD123", result.getVehicleNumber());
    }

    @Test
    void testDeleteVehicle_success() {
        Vehicle vehicle = new Vehicle();
        vehicle.setId(1L);

        when(vehicleRepository.findById(1L)).thenReturn(Optional.of(vehicle));

        assertDoesNotThrow(() -> vehicleService.deleteVehicle(1L));
        verify(vehicleRepository).delete(vehicle);
    }
}
