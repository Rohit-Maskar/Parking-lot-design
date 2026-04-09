package com.rohit.parking.DTOs;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AvailabilityResponse {
    private long smallAvailable;
    private long mediumAvailable;
    private long largeAvailable;
    private long totalAvailable;
}
