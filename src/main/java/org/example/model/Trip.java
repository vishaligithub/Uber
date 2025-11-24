package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Trip {

    private String id;
    private int riderId;
    private int driverId;
    private Location pickUp;
    private Location drop;
    private TripStatus tripStatus;
    private double amountToBePaid;
}
