package org.example.strategy.matchmaking;

import org.example.model.Driver;
import org.example.model.TripRequest;

public interface DriverScoringStrategy {

    abstract double calculateScore(TripRequest tripRequest, Driver driver);

}
