package com.vrs.controller;

import com.vrs.dto.VehicleDTO;
import com.vrs.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

//@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create Vehcile")
    public String createVehicle(@RequestBody VehicleDTO vehicleDTO) {
        return vehicleService.createOrUpdateVehicle(vehicleDTO);
    }

    @PutMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update Vehicle")
    public String updateVehicle(@RequestParam ("Vehcile ID") Long id,@RequestBody VehicleDTO vehicleDTO) {
        return vehicleService.createOrUpdateVehicle(vehicleDTO);
    }

    @GetMapping("/{vehicleNumber}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get Vehcile Details")
    public VehicleDTO getVehicle(@RequestParam ("vehicle_number") String vehicleNumber) {
        return vehicleService.getVehicleByNumber(vehicleNumber);
    }
}
