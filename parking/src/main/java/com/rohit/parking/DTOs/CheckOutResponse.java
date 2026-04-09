package com.rohit.parking.DTOs;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CheckOutResponse {
    private String ticketId;
    private String vehicleNumber;
    private String spotNumber;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double totalFee;
}
