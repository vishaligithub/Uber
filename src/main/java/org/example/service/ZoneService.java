package org.example.service;

import org.example.model.Location;
import org.example.model.ZoneType;

public interface ZoneService {
    ZoneType resolveZone(Location dropLocation);
}
