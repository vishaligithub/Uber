package org.example.strategy.distance;

import org.example.model.Location;

public class BasicDistanceStrategy implements DistanceStrategy {


    @Override
    public double calculateDistance(Location pickup, Location drop) {
        double dx = pickup.getLatitude() - drop.getLatitude();
        double dy = pickup.getLongitude() - drop.getLongitude();
        double distance = Math.sqrt(dx * dx + dy * dy);
        distance = Math.round(distance * 1000.0) / 1000.0;
        return  distance;
    }
}
