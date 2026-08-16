package com.spms.parking.dto;

import com.spms.parking.entity.ParkingStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ParkingResponse {
    private Long id;
    private Long ownerId;
    private String city;
    private String zone;
    private String location;
    private String spaceNumber;
    private ParkingStatus status;
    private BigDecimal pricePerHour;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
