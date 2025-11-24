package org.example.service;

import org.example.model.Driver;
import org.example.model.Trip;
import org.example.model.TripRequest;
import org.example.model.TripStatus;
import org.example.strategy.distance.DistanceStrategy;
import org.example.strategy.pricing.PriceEngine;
import org.example.strategy.pricing.PricingRuleFactory;
import org.example.strategy.pricing.PricingStrategy;

import java.util.List;
import java.util.UUID;

public class TripManager {

    private  final DriverService driverService;
    private  final DriverMatchingService driverMatchingService;
    private  final SurgeService surgeService;
    private  final ZoneService zoneService;
    private  final DistanceStrategy distanceStrategy;
    private final PriceEngine priceEngine;

    public TripManager(DriverService driverService, DriverMatchingService driverMatchingService,
                       SurgeService surgeService, ZoneService zoneService, DistanceStrategy distanceStrategy,
                       PriceEngine priceEngine){
        this.driverService = driverService;
        this.driverMatchingService = driverMatchingService;
        this.surgeService = surgeService;
        this.zoneService = zoneService;
        this.distanceStrategy = distanceStrategy;
        this.priceEngine = priceEngine;
    }

    public Trip createTrip(TripRequest tripRequest){
        List<Driver> availableDrivers =  driverService.getAvailableDrivers(tripRequest.getVehicleType(), false);
        Driver driver = driverMatchingService.matchDriver(availableDrivers,tripRequest);
        if (driver==null){
            throw new RuntimeException("Driver not found");
        }
        driverService.reserveDriver(driver);
        List<PricingStrategy> strategies = PricingRuleFactory.selectRules(tripRequest,distanceStrategy, zoneService, surgeService);
        double price = priceEngine.calculatePrice(tripRequest, strategies);
        System.out.println("Driver found "+driver.getName() + "with price "+price);
        return new Trip(UUID.randomUUID().toString(), tripRequest.getRiderId(), driver.getId(),tripRequest.getPickup(),
                tripRequest.getDrop(), TripStatus.CREATED, price);
    }
}
