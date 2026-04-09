package com.rohit.parking.service.impl;

import com.rohit.parking.enums.VehicleType;
import com.rohit.parking.service.FeeCalculationService;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class FeeCalculationServiceImpl implements FeeCalculationService {

    @Override
    public double calculateFee(VehicleType type, LocalDateTime entry, LocalDateTime exit) {
        long minutes = Duration.between(entry, exit).toMinutes();
        long hours = (long) Math.ceil(minutes / 60.0);

        if (hours == 0) hours = 1;

        double ratePerHour = switch (type) {
            case MOTORCYCLE -> 10;
            case CAR -> 20;
            case BUS -> 50;
        };

        return hours * ratePerHour;
    }
}
