package strategy;

import model.Driver;
import model.Rider;

import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy {

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {

        if (drivers.isEmpty()) {
            return null;
        }

        return drivers.get(drivers.size() - 1);
    }
}
