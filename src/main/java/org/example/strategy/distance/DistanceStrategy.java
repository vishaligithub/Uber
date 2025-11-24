package org.example.strategy.distance;

import org.example.model.Location;

public interface DistanceStrategy {


    abstract double calculateDistance(Location pickup, Location drop);
}
