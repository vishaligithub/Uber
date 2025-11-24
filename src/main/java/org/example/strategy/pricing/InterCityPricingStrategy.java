package org.example.strategy.pricing;

import org.example.model.PriceConfig;
import org.example.model.TripRequest;
import org.example.model.VehicleType;
import org.example.strategy.distance.DistanceStrategy;

import java.util.Map;

public class InterCityPricingStrategy implements PricingStrategy {

    private final DistanceStrategy distanceStrategy;
    public InterCityPricingStrategy(DistanceStrategy distanceStrategy){
        this.distanceStrategy = distanceStrategy;
    }

    private final Map<VehicleType, PriceConfig> priceConfigMap = Map.of(
            VehicleType.SEDAN, new PriceConfig(400, 20, 0),
            VehicleType.SUV, new PriceConfig(500, 25, 0)
    );
    private final double night_allowance = 150;

    @Override
    public double calculatePrice(TripRequest tripMetaData, double currentFare) {
        double distance = distanceStrategy.calculateDistance(tripMetaData.getPickup(), tripMetaData.getDrop());
        System.out.println("distance intercity"+distance);
        PriceConfig config = priceConfigMap.get(tripMetaData.getVehicleType());
        if (config==null){
            throw new RuntimeException("Config not present");
        }
        return  currentFare + config.getBaseFare() + config.getPricePerKm()*distance + night_allowance;
    }
}

