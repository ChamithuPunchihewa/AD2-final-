package com.spms.parking.controller;

import com.spms.parking.dto.CreateParkingRequest;
import com.spms.parking.dto.ParkingResponse;
import com.spms.parking.dto.UpdateParkingRequest;
import com.spms.parking.dto.UpdateStatusRequest;
import com.spms.parking.entity.ParkingStatus;
import com.spms.parking.service.ParkingSpaceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
@RequiredArgsConstructor
public class ParkingSpaceController {

    private final ParkingSpaceService parkingSpaceService;

    @PostMapping
    public ResponseEntity<ParkingResponse> createParkingSpace(@Valid @RequestBody CreateParkingRequest request) {
        return new ResponseEntity<>(parkingSpaceService.createParkingSpace(request), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ParkingResponse>> getAllParkingSpaces() {
        return ResponseEntity.ok(parkingSpaceService.getAllParkingSpaces());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParkingResponse> getParkingSpaceById(@PathVariable Long id) {
        return ResponseEntity.ok(parkingSpaceService.getParkingSpaceById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParkingResponse> updateParkingSpace(@PathVariable Long id, @Valid @RequestBody UpdateParkingRequest request) {
        return ResponseEntity.ok(parkingSpaceService.updateParkingSpace(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParkingSpace(@PathVariable Long id) {
        parkingSpaceService.deleteParkingSpace(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<ParkingResponse>> searchParkingSpaces(
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String zone,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) ParkingStatus status) {
        return ResponseEntity.ok(parkingSpaceService.searchParkingSpaces(city, zone, location, status));
    }

    @PostMapping("/{id}/reserve")
    public ResponseEntity<ParkingResponse> reserveParkingSpace(@PathVariable Long id) {
        return ResponseEntity.ok(parkingSpaceService.reserveParkingSpace(id));
    }

    @PostMapping("/{id}/release")
    public ResponseEntity<ParkingResponse> releaseParkingSpace(@PathVariable Long id) {
        return ResponseEntity.ok(parkingSpaceService.releaseParkingSpace(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ParkingResponse> updateStatus(@PathVariable Long id, @Valid @RequestBody UpdateStatusRequest request) {
        return ResponseEntity.ok(parkingSpaceService.updateStatus(id, request));
    }
}
