package org.example.strategy.pricing;

import org.example.model.TripRequest;

import java.util.List;

public class PriceEngine {

    public double calculatePrice(TripRequest request, List<PricingStrategy> rules){
        double fare = 0;

        for (PricingStrategy rule : rules){
            fare = rule.calculatePrice(request, fare);
        }

        return Math.round(fare*100.0)/100.0;
    }
}
