package com.spms.vehicle.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class VehicleResponse {
    private Long id;
    private String vehicleNumber;
    private String vehicleType;
    private Long userId;
    private boolean isInside;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
