package org.example.strategy.matchmaking;

import org.example.model.Driver;
import org.example.model.TripRequest;
import org.example.service.RoutingService;

public class ETAScoringStrategy implements DriverScoringStrategy{

    private final RoutingService routingService;

    public ETAScoringStrategy(RoutingService routingService){
        this.routingService = routingService;
    }

    @Override
    public double calculateScore(TripRequest tripRequest, Driver driver) {
        int eta = routingService.estimatePickUpETA(tripRequest.getPickup(), driver.getCurrentLoc());
        if (eta>15){
            return 0;
        }
        return 1.0/(1.0 + eta);
    }
}
