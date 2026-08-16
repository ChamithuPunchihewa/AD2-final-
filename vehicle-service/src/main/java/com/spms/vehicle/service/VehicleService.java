package com.spms.vehicle.service;

import com.spms.vehicle.dto.CreateVehicleRequest;
import com.spms.vehicle.dto.UpdateVehicleRequest;
import com.spms.vehicle.dto.VehicleResponse;

import java.util.List;

public interface VehicleService {
    VehicleResponse createVehicle(CreateVehicleRequest request);
    List<VehicleResponse> getAllVehicles();
    VehicleResponse getVehicleById(Long id);
    VehicleResponse updateVehicle(Long id, UpdateVehicleRequest request);
    void deleteVehicle(Long id);
    
    // Simulating entry and exit
    VehicleResponse recordEntry(Long id);
    VehicleResponse recordExit(Long id);
}
