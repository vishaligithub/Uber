package org.example.strategy.matchmaking;

import org.example.model.Driver;
import org.example.model.TripRequest;

public class IdleTimeScoreStrategy implements DriverScoringStrategy{

    private final int max_idle_cap_in_mins = 30;

    @Override
    public double calculateScore(TripRequest tripRequest, Driver driver) {
        return Math.min((double) driver.getIdleTimeInMins() /max_idle_cap_in_mins, 1.0);
    }
}
