package org.example.strategy.pricing;

import org.example.model.TripRequest;

public interface PricingStrategy {

    abstract double calculatePrice(TripRequest tripMetaData, double currentFare);
}
