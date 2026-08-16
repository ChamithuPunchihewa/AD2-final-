package com.spms.parking.repository;

import com.spms.parking.entity.ParkingSpace;
import com.spms.parking.entity.ParkingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ParkingSpaceRepository extends JpaRepository<ParkingSpace, Long>, JpaSpecificationExecutor<ParkingSpace> {
    boolean existsBySpaceNumberAndLocation(String spaceNumber, String location);
}
