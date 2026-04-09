package com.rohit.parking.service;

import com.rohit.parking.enums.VehicleType;

import java.time.LocalDateTime;

public interface FeeCalculationService {
    double calculateFee(VehicleType type, LocalDateTime entry, LocalDateTime exit);
}
