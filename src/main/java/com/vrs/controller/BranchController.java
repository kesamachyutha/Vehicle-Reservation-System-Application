package com.vrs.controller;

import com.vrs.dto.BranchDTO;
import com.vrs.model.Branch;
import com.vrs.repository.BranchRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
//import org.springframework.security.access.prepost.PreAuthorize;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/branches")
@Tag(name = "Branch", description = "APIs for managing branches")
public class BranchController {

    @Autowired
    private BranchRepository branchRepository;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Create a new branch")
    public ResponseEntity<Branch> createBranch(@Valid @RequestBody BranchDTO branchDTO) {
        Branch branch = new Branch();
        branch.setName(branchDTO.getName());
        branch.setLocation(branchDTO.getLocation());
        return ResponseEntity.ok(branchRepository.save(branch));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update an existing branch")
    public ResponseEntity<Branch> updateBranch(@RequestParam ("Branch ID") Long id, @Valid @RequestBody BranchDTO branchDTO) {
        Optional<Branch> optionalBranch = branchRepository.findById(id);
        if (optionalBranch.isPresent()) {
            Branch branch = optionalBranch.get();
            branch.setName(branchDTO.getName());
            branch.setLocation(branchDTO.getLocation());
            return ResponseEntity.ok(branchRepository.save(branch));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Operation(summary = "Get all branches")
    public ResponseEntity<List<Branch>> getAllBranches() {
        return ResponseEntity.ok(branchRepository.findAll());
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Operation(summary = "Get a branch by ID")
    public ResponseEntity<Branch> getBranchById(@RequestParam ("Branch ID") Long id) {
        return branchRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete a branch by ID")
    public ResponseEntity<String> deleteBranch(@RequestParam ("Branch ID") Long id) {
        if (branchRepository.existsById(id)) {
            branchRepository.deleteById(id);
            return ResponseEntity.ok("Branch deleted successfully");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
