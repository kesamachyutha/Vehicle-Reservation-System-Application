package com.vrs.controller;

import com.vrs.model.SparePart;

import com.vrs.service.SparePartService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/spare-parts")
public class SparePartController {

    @Autowired
    private SparePartService sparePartService;

    @PostMapping("/add")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Operation(summary = "Add Spare Part")
    public String addSparePart(@RequestBody SparePart part) {
        return sparePartService.addOrUpdateSparePart(part);
    }

    @GetMapping("/low-stock")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get Low Stock Parts")
    public List<SparePart> getLowStockParts() {

        return sparePartService.getLowStockParts();
    }
}
