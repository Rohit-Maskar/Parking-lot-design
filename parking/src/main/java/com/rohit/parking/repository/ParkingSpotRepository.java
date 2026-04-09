package com.rohit.parking.repository;

import com.rohit.parking.entity.ParkingSpot;
import com.rohit.parking.enums.SpotStatus;
import com.rohit.parking.enums.SpotType;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {

    long countByStatus(SpotStatus status);

    long countBySpotTypeAndStatus(SpotType spotType, SpotStatus status);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT p FROM ParkingSpot p
        WHERE p.status = 'AVAILABLE'
        AND p.spotType IN :spotTypes
        ORDER BY p.floorNumber ASC, p.spotNumber ASC
        """)
    List<ParkingSpot> findAvailableSpotsForUpdate(@Param("spotTypes") List<SpotType> spotTypes);
}
