package org.example.strategy.pricing;

import org.example.model.TripRequest;

public class PoolPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(TripRequest tripMetaData, double currentFare) {
        return 0;
    }
}
