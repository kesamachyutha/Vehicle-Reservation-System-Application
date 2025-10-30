package com.vrs.dto;

import jakarta.validation.constraints.NotBlank;

public class BranchDTO {
    @NotBlank(message = "Branch name is required")
    private String name;

    @NotBlank(message = "Branch location is required")
    private String location;
    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}

