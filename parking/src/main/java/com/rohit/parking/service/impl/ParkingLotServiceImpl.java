package com.rohit.parking.service.impl;

import com.rohit.parking.DTOs.*;
import com.rohit.parking.entity.*;
import com.rohit.parking.enums.*;
import com.rohit.parking.exceptions.NotFoundException;
import com.rohit.parking.exceptions.ParkingFullException;
import com.rohit.parking.repository.*;
import com.rohit.parking.service.FeeCalculationService;
import com.rohit.parking.service.ParkingLotService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ParkingLotServiceImpl implements ParkingLotService {

    private final VehicleRepository vehicleRepository;
    private final ParkingSpotRepository parkingSpotRepository;
    private final ParkingTicketRepository parkingTicketRepository;
    private final FeeCalculationService feeCalculationService;

    @Override
    @Transactional
    public CheckInResponse checkIn(CheckInRequest request) {

        // Save Vehicle if not exists
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleNumber())
                .orElseGet(() -> vehicleRepository.save(
                        Vehicle.builder()
                                .vehicleNumber(request.getVehicleNumber())
                                .vehicleType(request.getVehicleType())
                                .build()
                ));

        // Decide allowed spot types
        List<SpotType> allowedSpotTypes = switch (vehicle.getVehicleType()) {
            case MOTORCYCLE -> List.of(SpotType.SMALL, SpotType.MEDIUM);
            case CAR -> List.of(SpotType.MEDIUM, SpotType.LARGE);
            case BUS -> List.of(SpotType.LARGE);
        };

        // Lock and allocate spot
        List<ParkingSpot> availableSpots =
                parkingSpotRepository.findAvailableSpotsForUpdate(allowedSpotTypes);

        if (availableSpots.isEmpty()) {
            throw new ParkingFullException("No parking spot available for " + vehicle.getVehicleType());
        }

        ParkingSpot spot = availableSpots.get(0);
        spot.setStatus(SpotStatus.OCCUPIED);
        parkingSpotRepository.save(spot);

        // Generate Ticket
        String ticketId = UUID.randomUUID().toString();
        LocalDateTime entryTime = LocalDateTime.now();

        ParkingTicket ticket = ParkingTicket.builder()
                .ticketId(ticketId)
                .vehicleNumber(vehicle.getVehicleNumber())
                .vehicleType(vehicle.getVehicleType())
                .spotId(spot.getId())
                .spotNumber(spot.getSpotNumber())
                .floorNumber(spot.getFloorNumber())
                .entryTime(entryTime)
                .status(TicketStatus.ACTIVE)
                .build();

        parkingTicketRepository.save(ticket);

        return CheckInResponse.builder()
                .ticketId(ticketId)
                .vehicleNumber(vehicle.getVehicleNumber())
                .spotNumber(spot.getSpotNumber())
                .floorNumber(spot.getFloorNumber())
                .entryTime(entryTime)
                .build();
    }

    @Override
    @Transactional
    public CheckOutResponse checkOut(String ticketId) {

        ParkingTicket ticket = parkingTicketRepository
                .findByTicketIdAndStatus(ticketId, TicketStatus.ACTIVE)
                .orElseThrow(() -> new NotFoundException("Active ticket not found: " + ticketId));

        LocalDateTime exitTime = LocalDateTime.now();
        double fee = feeCalculationService.calculateFee(ticket.getVehicleType(), ticket.getEntryTime(), exitTime);

        ticket.setExitTime(exitTime);
        ticket.setTotalFee(fee);
        ticket.setStatus(TicketStatus.CLOSED);

        parkingTicketRepository.save(ticket);

        // Release spot
        ParkingSpot spot = parkingSpotRepository.findById(ticket.getSpotId())
                .orElseThrow(() -> new NotFoundException("Spot not found"));

        spot.setStatus(SpotStatus.AVAILABLE);
        parkingSpotRepository.save(spot);

        return CheckOutResponse.builder()
                .ticketId(ticket.getTicketId())
                .vehicleNumber(ticket.getVehicleNumber())
                .spotNumber(ticket.getSpotNumber())
                .entryTime(ticket.getEntryTime())
                .exitTime(exitTime)
                .totalFee(fee)
                .build();
    }

    @Override
    public AvailabilityResponse getAvailability() {

        long small = parkingSpotRepository.countBySpotTypeAndStatus(SpotType.SMALL, SpotStatus.AVAILABLE);
        long medium = parkingSpotRepository.countBySpotTypeAndStatus(SpotType.MEDIUM, SpotStatus.AVAILABLE);
        long large = parkingSpotRepository.countBySpotTypeAndStatus(SpotType.LARGE, SpotStatus.AVAILABLE);

        return AvailabilityResponse.builder()
                .smallAvailable(small)
                .mediumAvailable(medium)
                .largeAvailable(large)
                .totalAvailable(small + medium + large)
                .build();
    }
}
