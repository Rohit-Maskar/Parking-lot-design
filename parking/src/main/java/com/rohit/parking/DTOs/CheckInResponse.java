package com.rohit.parking.DTOs;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CheckInResponse {
    private String ticketId;
    private String vehicleNumber;
    private String spotNumber;
    private int floorNumber;
    private LocalDateTime entryTime;
}
