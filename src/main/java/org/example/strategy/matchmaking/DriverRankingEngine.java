package org.example.strategy.matchmaking;

import org.example.model.Driver;
import org.example.model.TripRequest;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class DriverRankingEngine {

    private final Map<DriverScoringStrategy, Double> strategyWeightsMap;

    public DriverRankingEngine(Map<DriverScoringStrategy, Double> strategyWeightsMap){
        this.strategyWeightsMap = strategyWeightsMap;
    }

    public Driver findBestDriver(List<Driver> drivers, TripRequest tripRequest){

        return drivers.stream()
                .max(Comparator.comparingDouble(d -> {
                    double finalScore = calculateFinalScore(d, tripRequest);
                    System.out.println("driver "+d.getName()+ " final score "+finalScore);
                    return finalScore;
                }))
                .orElse(null);

    }

    private double calculateFinalScore(Driver driver, TripRequest request){
        return strategyWeightsMap.entrySet().stream()
                .mapToDouble(entry ->{
                    DriverScoringStrategy strategy = entry.getKey();
                    double score = strategy.calculateScore(request, driver);
                    System.out.println("driver score "+driver.getName()+" score "+score+ " strategy "+strategy);
                    return score * entry.getValue();
                }).sum();
    }
}
