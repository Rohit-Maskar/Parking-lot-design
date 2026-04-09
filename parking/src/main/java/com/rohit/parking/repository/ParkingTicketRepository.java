package com.rohit.parking.repository;

import com.rohit.parking.entity.ParkingTicket;
import com.rohit.parking.enums.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, String> {

    Optional<ParkingTicket> findByTicketIdAndStatus(String ticketId, TicketStatus status);
}
