package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TripRequest {

    private Location pickup;
    private Location drop;
    private VehicleType vehicleType;
    private TripType tripType;
    private int riderId;
//    private long tripStartTime;
}
