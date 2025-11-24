package org.example.strategy.pricing;

import org.example.model.TripRequest;
import org.example.service.SurgeService;

public class SurgePricingStrategy implements PricingStrategy {

    private final SurgeService surgeService;

    public SurgePricingStrategy(SurgeService surgeService){
        this.surgeService = surgeService;
    }

    @Override
    public double calculatePrice(TripRequest tripMetaData, double currentFare) {
        double multiplier = surgeService.getSurgeMultiplier(tripMetaData.getPickup());
        return multiplier * currentFare;
    }
}
