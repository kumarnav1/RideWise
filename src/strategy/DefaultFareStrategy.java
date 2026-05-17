package strategy;

import model.Ride;

public class DefaultFareStrategy implements FareStrategy {

    @Override
    public double calculateFare(Ride ride) {

        double baseFare = 50;
        double perKm = 12;

        return baseFare + (ride.getDistance() * perKm);
    }
}
