package com.spms.parking.service;

import com.spms.parking.dto.CreateParkingRequest;
import com.spms.parking.dto.ParkingResponse;
import com.spms.parking.dto.UpdateParkingRequest;
import com.spms.parking.dto.UpdateStatusRequest;
import com.spms.parking.entity.ParkingSpace;
import com.spms.parking.entity.ParkingStatus;
import com.spms.parking.exception.ConflictException;
import com.spms.parking.exception.InvalidStateTransitionException;
import com.spms.parking.exception.ResourceNotFoundException;
import com.spms.parking.repository.ParkingSpaceRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ParkingSpaceServiceImpl implements ParkingSpaceService {

    private final ParkingSpaceRepository parkingSpaceRepository;

    @Override
    public ParkingResponse createParkingSpace(CreateParkingRequest request) {
        log.info("Creating parking space: {} in {}", request.getSpaceNumber(), request.getLocation());

        if (parkingSpaceRepository.existsBySpaceNumberAndLocation(request.getSpaceNumber(), request.getLocation())) {
            throw new ConflictException("Parking space with this number already exists at the given location");
        }

        ParkingSpace space = ParkingSpace.builder()
                .ownerId(request.getOwnerId())
                .city(request.getCity())
                .zone(request.getZone())
                .location(request.getLocation())
                .spaceNumber(request.getSpaceNumber())
                .pricePerHour(request.getPricePerHour())
                .status(ParkingStatus.AVAILABLE)
                .build();

        return mapToResponse(parkingSpaceRepository.save(space));
    }

    @Override
    public List<ParkingResponse> getAllParkingSpaces() {
        return parkingSpaceRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ParkingResponse getParkingSpaceById(Long id) {
        ParkingSpace space = getSpaceOrThrow(id);
        return mapToResponse(space);
    }

    @Override
    public ParkingResponse updateParkingSpace(Long id, UpdateParkingRequest request) {
        ParkingSpace space = getSpaceOrThrow(id);
        space.setPricePerHour(request.getPricePerHour());
        return mapToResponse(parkingSpaceRepository.save(space));
    }

    @Override
    public void deleteParkingSpace(Long id) {
        if (!parkingSpaceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Parking space not found with id: " + id);
        }
        parkingSpaceRepository.deleteById(id);
    }

    @Override
    public List<ParkingResponse> searchParkingSpaces(String city, String zone, String location, ParkingStatus status) {
        Specification<ParkingSpace> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (city != null && !city.isEmpty()) {
                predicates.add(cb.equal(cb.lower(root.get("city")), city.toLowerCase()));
            }
            if (zone != null && !zone.isEmpty()) {
                predicates.add(cb.equal(cb.lower(root.get("zone")), zone.toLowerCase()));
            }
            if (location != null && !location.isEmpty()) {
                predicates.add(cb.equal(cb.lower(root.get("location")), location.toLowerCase()));
            }
            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return parkingSpaceRepository.findAll(spec).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ParkingResponse reserveParkingSpace(Long id) {
        ParkingSpace space = getSpaceOrThrow(id);

        if (space.getStatus() != ParkingStatus.AVAILABLE) {
            throw new InvalidStateTransitionException("Cannot reserve space. Current status is " + space.getStatus());
        }

        space.setStatus(ParkingStatus.RESERVED);
        log.info("Reserved parking space: {}", id);
        return mapToResponse(parkingSpaceRepository.save(space));
    }

    @Override
    public ParkingResponse releaseParkingSpace(Long id) {
        ParkingSpace space = getSpaceOrThrow(id);

        if (space.getStatus() == ParkingStatus.AVAILABLE) {
            throw new InvalidStateTransitionException("Parking space is already available");
        }

        space.setStatus(ParkingStatus.AVAILABLE);
        log.info("Released parking space: {}", id);
        return mapToResponse(parkingSpaceRepository.save(space));
    }

    @Override
    public ParkingResponse updateStatus(Long id, UpdateStatusRequest request) {
        ParkingSpace space = getSpaceOrThrow(id);
        ParkingStatus currentStatus = space.getStatus();
        ParkingStatus newStatus = request.getStatus();

        // Validation for simulated manual/IoT updates
        if (currentStatus == ParkingStatus.AVAILABLE && newStatus == ParkingStatus.OCCUPIED) {
            // allowed (drive-in without reservation)
        } else if (currentStatus == ParkingStatus.RESERVED && newStatus == ParkingStatus.OCCUPIED) {
            // allowed (arrived after reservation)
        } else if (currentStatus == ParkingStatus.OCCUPIED && newStatus == ParkingStatus.AVAILABLE) {
            // allowed (left)
        } else if (currentStatus == newStatus) {
             throw new InvalidStateTransitionException("Status is already " + currentStatus);
        } else {
             throw new InvalidStateTransitionException("Cannot transition from " + currentStatus + " to " + newStatus);
        }

        space.setStatus(newStatus);
        return mapToResponse(parkingSpaceRepository.save(space));
    }

    private ParkingSpace getSpaceOrThrow(Long id) {
        return parkingSpaceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Parking space not found with id: " + id));
    }

    private ParkingResponse mapToResponse(ParkingSpace space) {
        return ParkingResponse.builder()
                .id(space.getId())
                .ownerId(space.getOwnerId())
                .city(space.getCity())
                .zone(space.getZone())
                .location(space.getLocation())
                .spaceNumber(space.getSpaceNumber())
                .status(space.getStatus())
                .pricePerHour(space.getPricePerHour())
                .createdAt(space.getCreatedAt())
                .updatedAt(space.getUpdatedAt())
                .build();
    }
}
