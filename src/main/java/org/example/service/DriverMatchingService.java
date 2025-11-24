package org.example.service;

import org.example.model.Driver;
import org.example.model.TripRequest;
import org.example.strategy.distance.BasicDistanceStrategy;
import org.example.strategy.matchmaking.DriverRankingEngine;
import org.example.strategy.matchmaking.ETAScoringStrategy;
import org.example.strategy.matchmaking.IdleTimeScoreStrategy;
import org.example.strategy.matchmaking.RatingScoreStrategy;

import java.util.List;
import java.util.Map;

public class DriverMatchingService {

    private  static  final RoutingService routingService = new MockRoutingService(new BasicDistanceStrategy());

    public Driver matchDriver(List<Driver> availableDrivers, TripRequest tripRequest){
        DriverRankingEngine engine = new DriverRankingEngine(Map.of(
                new ETAScoringStrategy(routingService), 0.50,
                new IdleTimeScoreStrategy(), 0.15,
                new RatingScoreStrategy(), 0.25
        ));
        return engine.findBestDriver(availableDrivers, tripRequest);
    }
}
