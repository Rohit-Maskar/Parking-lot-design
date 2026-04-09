package com.rohit.parking.controller;

import com.rohit.parking.DTOs.*;
import com.rohit.parking.service.ParkingLotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/parking")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingLotService parkingLotService;

    @PostMapping("/checkin")
    public CheckInResponse checkIn(@Valid @RequestBody CheckInRequest request) {
        return parkingLotService.checkIn(request);
    }

    @PostMapping("/checkout/{ticketId}")
    public CheckOutResponse checkOut(@PathVariable String ticketId) {
        return parkingLotService.checkOut(ticketId);
    }

    @GetMapping("/availability")
    public AvailabilityResponse availability() {
        return parkingLotService.getAvailability();
    }
}
