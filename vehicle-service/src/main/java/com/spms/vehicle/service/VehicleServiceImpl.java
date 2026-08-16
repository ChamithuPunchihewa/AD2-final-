package com.spms.vehicle.service;

import com.spms.vehicle.dto.CreateVehicleRequest;
import com.spms.vehicle.dto.UpdateVehicleRequest;
import com.spms.vehicle.dto.VehicleResponse;
import com.spms.vehicle.entity.Vehicle;
import com.spms.vehicle.exception.BadRequestException;
import com.spms.vehicle.exception.ConflictException;
import com.spms.vehicle.exception.ResourceNotFoundException;
import com.spms.vehicle.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    public VehicleResponse createVehicle(CreateVehicleRequest request) {
        log.info("Creating new vehicle: {}", request.getVehicleNumber());
        
        if (vehicleRepository.existsByVehicleNumber(request.getVehicleNumber())) {
            throw new ConflictException("Vehicle with this number already exists");
        }

        Vehicle vehicle = Vehicle.builder()
                .vehicleNumber(request.getVehicleNumber())
                .vehicleType(request.getVehicleType())
                .userId(request.getUserId())
                .isInside(false)
                .build();

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return mapToResponse(savedVehicle);
    }

    @Override
    public List<VehicleResponse> getAllVehicles() {
        return vehicleRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VehicleResponse getVehicleById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));
        return mapToResponse(vehicle);
    }

    @Override
    public VehicleResponse updateVehicle(Long id, UpdateVehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));

        vehicle.setVehicleType(request.getVehicleType());
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        
        return mapToResponse(updatedVehicle);
    }

    @Override
    public void deleteVehicle(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicle not found with id: " + id);
        }
        vehicleRepository.deleteById(id);
    }

    @Override
    public VehicleResponse recordEntry(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));
        
        if (vehicle.isInside()) {
            throw new BadRequestException("Vehicle is already inside the parking area");
        }
        
        vehicle.setInside(true);
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        log.info("Recorded entry for vehicle: {}", id);
        
        // In Step 10, we will communicate with Parking Service here to update slot status if needed.
        
        return mapToResponse(updatedVehicle);
    }

    @Override
    public VehicleResponse recordExit(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + id));
        
        if (!vehicle.isInside()) {
            throw new BadRequestException("Vehicle is already outside");
        }
        
        vehicle.setInside(false);
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        log.info("Recorded exit for vehicle: {}", id);
        
        return mapToResponse(updatedVehicle);
    }

    private VehicleResponse mapToResponse(Vehicle vehicle) {
        return VehicleResponse.builder()
                .id(vehicle.getId())
                .vehicleNumber(vehicle.getVehicleNumber())
                .vehicleType(vehicle.getVehicleType())
                .userId(vehicle.getUserId())
                .isInside(vehicle.isInside())
                .createdAt(vehicle.getCreatedAt())
                .updatedAt(vehicle.getUpdatedAt())
                .build();
    }
}
