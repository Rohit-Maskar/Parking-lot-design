package com.rohit.parking.service;

import com.rohit.parking.DTOs.*;

public interface ParkingLotService {
    CheckInResponse checkIn(CheckInRequest request);
    CheckOutResponse checkOut(String ticketId);
    AvailabilityResponse getAvailability();
}
