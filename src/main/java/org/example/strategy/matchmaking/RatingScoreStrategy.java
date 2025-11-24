package org.example.strategy.matchmaking;

import org.example.model.Driver;
import org.example.model.TripRequest;

public class RatingScoreStrategy implements DriverScoringStrategy{

    @Override
    public double calculateScore(TripRequest tripRequest, Driver driver) {
        double normalized = driver.getRating()/5.0;
        return normalized * normalized;
    }
}
