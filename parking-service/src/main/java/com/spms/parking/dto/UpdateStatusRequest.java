package com.spms.parking.dto;

import com.spms.parking.entity.ParkingStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStatusRequest {
    @NotNull(message = "Status is required")
    private ParkingStatus status;
}
