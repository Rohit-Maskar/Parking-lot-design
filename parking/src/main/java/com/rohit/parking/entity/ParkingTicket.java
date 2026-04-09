package com.rohit.parking.entity;

import com.rohit.parking.enums.TicketStatus;
import com.rohit.parking.enums.VehicleType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingTicket {
    @Id
    private String ticketId;

    private String vehicleNumber;

    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;

    private Long spotId;
    private String spotNumber;
    private int floorNumber;

    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    private double totalFee;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;
}
