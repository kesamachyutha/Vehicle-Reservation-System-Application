package com.vrs.service;

import com.vrs.dto.SearchCriteriaDTO;
import com.vrs.dto.VehicleDTO;
import com.vrs.exception.InvalidVehicleDataException;
import com.vrs.exception.VehicleNotFoundException;
import com.vrs.model.Branch;
import com.vrs.model.Vehicle;
import com.vrs.repository.VehicleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    private static final Logger logger = LoggerFactory.getLogger(VehicleService.class);

    public String createOrUpdateVehicle(VehicleDTO dto) {
      logger.info("creating /update vehicle: {}", dto.getVehicleNumber());

        if (dto.getVehicleNumber() == null || dto.getVehicleType() == null || dto.getBranchId() == null) {
            logger.warn("Vehicle creation/update failed: missing mandatory fields for vehicleNumber {}", dto.getVehicleNumber());
            throw new InvalidVehicleDataException("Please update the highlighted mandatory field(s).");
        }

        Vehicle vehicle = vehicleRepository.findByVehicleNumber(dto.getVehicleNumber());
        boolean isNew = (vehicle == null);

        if (isNew) {
            vehicle = new Vehicle();
            logger.info("Creating new vehicle record for: {}", dto.getVehicleNumber());
        } else {
            logger.info("Updating existing vehicle record for: {}", dto.getVehicleNumber());
        }

        vehicle.setVehicleNumber(dto.getVehicleNumber());
        vehicle.setVehicleType(dto.getVehicleType());
        vehicle.setInsuranceType(dto.getInsuranceType());
        vehicle.setInsuranceExpiryDate(dto.getInsuranceExpiryDate());
        vehicle.setLastServicedDate(dto.getLastServicedDate());
        vehicle.setServiceDueDate(dto.getServiceDueDate());

        Branch branch = new Branch();
        branch.setId(dto.getBranchId());
        vehicle.setBranch(branch);

        vehicleRepository.save(vehicle);
        logger.info("Vehicle details saved successfully for: {}", dto.getVehicleNumber());

        return "Vehicle details saved successfully";
    }

    public VehicleDTO getVehicleByNumber(String vehicleNumber) {
        logger.info("Fetching vehicle details for vehicleNumber: {}", vehicleNumber);

        Vehicle vehicle = vehicleRepository.findByVehicleNumber(vehicleNumber);
        if (vehicle == null) {
            logger.warn("Vehicle not found for vehicleNumber: {}", vehicleNumber);
            throw new VehicleNotFoundException("Vehicle with number " + vehicleNumber + " not found.");
        }

        VehicleDTO dto = new VehicleDTO();
        dto.setVehicleNumber(vehicle.getVehicleNumber());
        dto.setVehicleType(vehicle.getVehicleType());
        dto.setBranchId(vehicle.getBranch().getId());
        dto.setInsuranceType(vehicle.getInsuranceType());
        dto.setInsuranceExpiryDate(vehicle.getInsuranceExpiryDate());
        dto.setLastServicedDate(vehicle.getLastServicedDate());
        dto.setServiceDueDate(vehicle.getServiceDueDate());

        logger.info("Vehicle details retrieved successfully for: {}", vehicleNumber);
        return dto;
    }

    public List<VehicleDTO> searchVehicles(SearchCriteriaDTO criteria) {
        logger.info("Searching vehicles with criteria: branchId={}, vehicleType={}, insuranceExpiryMonth={}, serviceDueMonth={}",
                criteria.getBranchId(), criteria.getVehicleType(), criteria.getInsuranceExpiryMonth(), criteria.getServiceDueMonth());

        List<Vehicle> vehicles = vehicleRepository.findByBranchIdAndVehicleTypeContainingIgnoreCase(
                criteria.getBranchId(), criteria.getVehicleType());

        List<VehicleDTO> result = vehicles.stream().filter(vehicle -> {
            boolean matchInsurance = criteria.getInsuranceExpiryMonth() == null ||
                    vehicle.getInsuranceExpiryDate().getMonthValue() == criteria.getInsuranceExpiryMonth();
            boolean matchService = criteria.getServiceDueMonth() == null ||
                    vehicle.getServiceDueDate().getMonthValue() == criteria.getServiceDueMonth();
            return matchInsurance && matchService;
        }).map(vehicle -> {
            VehicleDTO dto = new VehicleDTO();
            dto.setVehicleNumber(vehicle.getVehicleNumber());
            dto.setVehicleType(vehicle.getVehicleType());
            dto.setBranchId(vehicle.getBranch().getId());
            dto.setInsuranceType(vehicle.getInsuranceType());
            dto.setInsuranceExpiryDate(vehicle.getInsuranceExpiryDate());
            dto.setLastServicedDate(vehicle.getLastServicedDate());
            dto.setServiceDueDate(vehicle.getServiceDueDate());
            return dto;
        }).collect(Collectors.toList());

        logger.info("Found {} vehicles matching search criteria", result.size());
        return result;
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException("Vehicle not found with ID: " + id));
    }

    public Vehicle updateVehicle(Long id, Vehicle updatedVehicle) {
        Vehicle existingVehicle = getVehicleById(id);
        existingVehicle.setVehicleNumber(updatedVehicle.getVehicleNumber());
        existingVehicle.setVehicleType(updatedVehicle.getVehicleType());
        existingVehicle.setInsuranceType(updatedVehicle.getInsuranceType());
        existingVehicle.setInsuranceExpiryDate(updatedVehicle.getInsuranceExpiryDate());
        existingVehicle.setLastServicedDate(updatedVehicle.getLastServicedDate());
        existingVehicle.setServiceDueDate(updatedVehicle.getServiceDueDate());
        existingVehicle.setBranch(updatedVehicle.getBranch());
        return vehicleRepository.save(existingVehicle);
    }

    public void deleteVehicle(Long id) {
        Vehicle vehicle = getVehicleById(id);
        vehicleRepository.delete(vehicle);
    }

}
