package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Driver {

    private int id;
    private String name;
    private VehicleType vehicleType;
    private boolean availability;
    private Location currentLoc;
    private double rating;
    private int idleTimeInMins;

}
