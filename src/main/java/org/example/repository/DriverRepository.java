package org.example.repository;

import org.example.model.Driver;

import java.util.List;

public interface DriverRepository {
    void save(Driver driver);
    List<Driver> findAll();
}
