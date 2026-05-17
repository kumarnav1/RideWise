package service;

import model.*;
import repository.RideRepository;
import strategy.FareStrategy;
import strategy.RideMatchingStrategy;

import java.util.List;
import java.util.UUID;

public class RideService {

    private final RideRepository rideRepository;
    private final RiderService riderService;
    private final DriverService driverService;

    private final RideMatchingStrategy rideMatchingStrategy;
    private final FareStrategy fareStrategy;

    public RideService(
            RideRepository rideRepository,
            RiderService riderService,
            DriverService driverService,
            RideMatchingStrategy rideMatchingStrategy,
            FareStrategy fareStrategy) {

        this.rideRepository = rideRepository;
        this.riderService = riderService;
        this.driverService = driverService;
        this.rideMatchingStrategy = rideMatchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(String riderId,
                            double distance) {

        Rider rider =
                riderService.getRiderById(riderId);

        if (rider == null) {
            throw new RuntimeException("Rider not found");
        }

        List<Driver> availableDrivers =
                driverService.getAvailableDrivers();

        if (availableDrivers.isEmpty()) {
            throw new RuntimeException("No drivers available");
        }

        Driver driver =
                rideMatchingStrategy.findDriver(
                        rider,
                        availableDrivers
                );

        Ride ride = new Ride(
                UUID.randomUUID().toString(),
                rider,
                driver,
                distance,
                RideStatus.ASSIGNED
        );

        rideRepository.save(ride);

        driverService.updateAvailability(
                driver.getId(),
                false
        );

        return ride;
    }

    public FareReceipt completeRide(String rideId) {

        Ride ride = rideRepository.findById(rideId);

        if (ride == null) {
            throw new RuntimeException("Ride not found");
        }

        ride.setStatus(RideStatus.COMPLETED);

        driverService.updateAvailability(
                ride.getDriver().getId(),
                true
        );

        double amount =
                fareStrategy.calculateFare(ride);

        return new FareReceipt(
                ride.getId(),
                amount
        );
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }
}
