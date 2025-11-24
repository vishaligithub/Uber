package org.example.service;

import org.example.model.Location;
import org.example.model.ZoneType;

public class MockZoneService implements ZoneService{

    @Override
    public ZoneType resolveZone(Location dropLocation) {
        //mock demo logic
        if (dropLocation.getLatitude()>12.5) return ZoneType.AIRPORT;
        else return ZoneType.CITY;
    }
}
