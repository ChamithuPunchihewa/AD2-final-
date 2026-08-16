package com.spms.parking.service;

import com.spms.parking.dto.CreateParkingRequest;
import com.spms.parking.dto.ParkingResponse;
import com.spms.parking.dto.UpdateParkingRequest;
import com.spms.parking.dto.UpdateStatusRequest;
import com.spms.parking.entity.ParkingStatus;

import java.util.List;

public interface ParkingSpaceService {
    ParkingResponse createParkingSpace(CreateParkingRequest request);
    List<ParkingResponse> getAllParkingSpaces();
    ParkingResponse getParkingSpaceById(Long id);
    ParkingResponse updateParkingSpace(Long id, UpdateParkingRequest request);
    void deleteParkingSpace(Long id);
    
    List<ParkingResponse> searchParkingSpaces(String city, String zone, String location, ParkingStatus status);
    
    ParkingResponse reserveParkingSpace(Long id);
    ParkingResponse releaseParkingSpace(Long id);
    ParkingResponse updateStatus(Long id, UpdateStatusRequest request);
}
