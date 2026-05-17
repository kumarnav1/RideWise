package strategy;

import model.Driver;
import model.Rider;

import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {

        if (drivers.isEmpty()) {
            return null;
        }

        return drivers.get(0);
    }
}
