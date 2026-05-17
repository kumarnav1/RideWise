package repository;

import model.Driver;

import java.util.*;

public class DriverRepository {

    private final Map<String, Driver> drivers = new HashMap<>();

    public void save(Driver driver) {
        drivers.put(driver.getId(), driver);
    }

    public Driver findById(String id) {
        return drivers.get(id);
    }

    public List<Driver> findAll() {
        return new ArrayList<>(drivers.values());
    }
}
