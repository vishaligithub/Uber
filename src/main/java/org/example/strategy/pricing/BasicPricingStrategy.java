package org.example.strategy.pricing;

import org.example.model.PriceConfig;
import org.example.model.TripRequest;
import org.example.model.VehicleType;
import org.example.strategy.distance.DistanceStrategy;

import java.util.Map;

public class BasicPricingStrategy implements PricingStrategy {

    private double default_avg_speed_per_hr = 30;
    // TODO: calculate ETA using multiple strategies

    private DistanceStrategy distanceStrategy;

    private static final Map<VehicleType, PriceConfig> priceConfigMap = Map.of(
            VehicleType.BIKE, new PriceConfig(20, 10, 2),
            VehicleType.AUTO, new PriceConfig(40, 20, 5),
            VehicleType.SEDAN, new PriceConfig(70, 30, 10),
            VehicleType.SUV, new PriceConfig(90, 40, 15));

    public BasicPricingStrategy(DistanceStrategy distanceStrategy){
        this.distanceStrategy = distanceStrategy;
    }

    @Override
    public double calculatePrice(TripRequest tripMetaData, double currentFare) {
        double distance = distanceStrategy.calculateDistance(tripMetaData.getPickup(), tripMetaData.getDrop());
        System.out.println("distance "+distance);
        int eta = calculateETAInMins(distance);

        PriceConfig config = priceConfigMap.get(tripMetaData.getVehicleType());
        if (config==null){
            throw new RuntimeException("Config not present");
        }
        return currentFare + config.getBaseFare() + (distance * config.getPricePerKm()) + (eta * config.getPricePerMin());
    }

    private int calculateETAInMins(double distanceInKms){
        int hrs = (int) (distanceInKms/default_avg_speed_per_hr);
        return hrs*60;
    }
}
