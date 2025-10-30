package com.vrs.controller;

import com.vrs.dto.SearchCriteriaDTO;
import com.vrs.dto.VehicleDTO;
import com.vrs.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    @Autowired

    private VehicleService vehicleService;

    @PostMapping("/vehicles")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Search vehicle details")
    public List<VehicleDTO> searchVehicles(@RequestBody SearchCriteriaDTO criteria) {
        return vehicleService.searchVehicles(criteria);
    }
}
