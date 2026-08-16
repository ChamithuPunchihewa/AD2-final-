package com.spms.vehicle.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UpdateVehicleRequest {
    @NotBlank(message = "Vehicle type is required")
    private String vehicleType;
}
