package org.example.service;

import org.example.model.Location;

public class MockSurgeService implements SurgeService{

    @Override
    public double getSurgeMultiplier(Location pickup) {

        if (pickup.getLatitude() > 12.95) return 1.35;
        if (pickup.getLatitude() > 10) return 1.15;
        return 1.0;
    }
}
