package org.example;

import org.example.model.Trip;
import org.example.model.TripRequest;
import org.example.repository.InMemoryDriverRepository;
import org.example.service.*;
import org.example.strategy.distance.BasicDistanceStrategy;
import org.example.strategy.pricing.PriceEngine;

public class TripAPI {

    private final TripManager tripManager;

    public TripAPI(){
        this.tripManager = new TripManager(new DriverService(new InMemoryDriverRepository()), new DriverMatchingService(),
                new MockSurgeService(), new MockZoneService(),new BasicDistanceStrategy(), new PriceEngine());
    }

    public Trip book(TripRequest request){
        return tripManager.createTrip(request);
    }
}
