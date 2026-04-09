package com.rohit.parking.DTOs;

import com.rohit.parking.enums.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CheckInRequest {

    @NotBlank
    private String vehicleNumber;

    @NotNull
    private VehicleType vehicleType;
}
