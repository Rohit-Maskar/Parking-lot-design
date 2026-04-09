package com.rohit.parking.exceptions;

public class ParkingFullException extends RuntimeException {
    public ParkingFullException(String msg) {
        super(msg);
    }
}