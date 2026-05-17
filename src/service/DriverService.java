package service;

import model.Driver;
import repository.DriverRepository;

import java.util.List;
import java.util.stream.Collectors;

public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public void registerDriver(String id,
                               String name,
                               String location) {

        Driver driver = new Driver(id, name, location);
        driverRepository.save(driver);
    }

    public List<Driver> getAvailableDrivers() {

        return driverRepository.findAll()
                .stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }

    public void updateAvailability(String driverId,
                                   boolean available) {

        Driver driver = driverRepository.findById(driverId);

        if (driver != null) {
            driver.setAvailable(available);
        }
    }
}
