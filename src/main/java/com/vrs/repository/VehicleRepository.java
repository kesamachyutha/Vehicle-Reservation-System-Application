package com.vrs.repository;

import com.vrs.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByBranchIdAndVehicleTypeContainingIgnoreCase(Long branchId, String vehicleType);
    List<Vehicle> findByInsuranceExpiryDateBetween(LocalDate start, LocalDate end);
    List<Vehicle> findByServiceDueDateBetween(LocalDate start, LocalDate end);
    Vehicle findByVehicleNumber(String vehicleNumber);
}
