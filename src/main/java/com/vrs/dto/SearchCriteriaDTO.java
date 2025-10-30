package com.vrs.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class SearchCriteriaDTO {
    @NotNull(message = "Branch ID is required")
    private Long branchId;

    @NotBlank(message = "Vehicle type is required")
    private String vehicleType;

    @Min(value = 1, message = "Insurance expiry month must be between 1 and 12")
    @Max(value = 12, message = "Insurance expiry month must be between 1 and 12")
    private Integer insuranceExpiryMonth;

    @Min(value = 1, message = "Service due month must be between 1 and 12")
    @Max(value = 12, message = "Service due month must be between 1 and 12")
    private Integer serviceDueMonth;

    // Getters and Setters

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public Integer getInsuranceExpiryMonth() {
        return insuranceExpiryMonth;
    }

    public void setInsuranceExpiryMonth(Integer insuranceExpiryMonth) {
        this.insuranceExpiryMonth = insuranceExpiryMonth;
    }

    public Integer getServiceDueMonth() {
        return serviceDueMonth;
    }

    public void setServiceDueMonth(Integer serviceDueMonth) {
        this.serviceDueMonth = serviceDueMonth;
    }
}
