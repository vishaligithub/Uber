package org.example.service;

import org.example.model.Driver;
import org.example.model.Location;
import org.example.model.VehicleType;
import org.example.repository.DriverRepository;

import java.util.List;


public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository){
        this.driverRepository = driverRepository;
    }

    public void registerDriver(String name, int id, VehicleType vehicleType, Location location, int rating , int idleTime) {
        driverRepository.save(new Driver(id, name, vehicleType, false, location, rating, idleTime));
    }

    public List<Driver> getAvailableDrivers(VehicleType vehicleType, boolean anyVehicle){
        List<Driver> drivers = driverRepository.findAll();
        if (anyVehicle) {
            return drivers;
        }
        return drivers.stream()
                .filter(driver -> driver.getVehicleType().equals(vehicleType))
                .filter(Driver::isAvailability)
                .toList();
    }

    public void reserveDriver(Driver driver){
        driver.setAvailability(false);
        driverRepository.save(driver);
    }
}
