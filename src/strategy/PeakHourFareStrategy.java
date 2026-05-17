package strategy;

import model.Ride;

public class PeakHourFareStrategy implements FareStrategy {

    @Override
    public double calculateFare(Ride ride) {

        double baseFare = 80;
        double perKm = 18;

        return baseFare + (ride.getDistance() * perKm);
    }
}
