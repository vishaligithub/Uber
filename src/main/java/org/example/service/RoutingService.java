package org.example.service;

import org.example.model.Location;

public interface RoutingService {

    abstract int estimatePickUpETA(Location pickUp, Location driverLocation);
}
