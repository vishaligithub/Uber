package org.example.repository;

import org.example.model.Driver;
import org.example.model.Location;
import org.example.model.VehicleType;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDriverRepository implements DriverRepository{

    private  final Map<Integer, Driver> driverMap = new ConcurrentHashMap<>(Map.of(
            21, new Driver(21, "keeth", VehicleType.SEDAN, true, new Location(10, 13), 4.0, 10),
            22, new Driver(22, "prince", VehicleType.SEDAN, true, new Location(7, 8), 4.9, 5),
            23, new Driver(23, "suresh", VehicleType.AUTO, true, new Location(9, 2), 5.0, 9)));

    @Override
    public void save(Driver driver) {
        driverMap.put(driver.getId(), driver);
    }

    @Override
    public List<Driver> findAll() {
        return driverMap.values().stream().toList();
    }

}
