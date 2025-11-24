package org.example.service;

import org.example.model.Location;
import org.example.strategy.distance.DistanceStrategy;

public class MockRoutingService implements RoutingService{

    private final DistanceStrategy distanceStrategy;
    private static final int avg_speed_kmph = 10;

    public MockRoutingService(DistanceStrategy distanceStrategy){
        this.distanceStrategy = distanceStrategy;
    }

    @Override
    public int estimatePickUpETA(Location pickUp, Location driverLocation) {
        double distance = distanceStrategy.calculateDistance(pickUp, driverLocation);
        double hrs = distance/10;
        System.out.println("distance "+distance + " eta "+(int) Math.ceil(hrs*60) );
        return (int) Math.ceil(hrs*60);
    }
}
