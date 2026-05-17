package repository;

import model.Ride;

import java.util.*;

public class RideRepository {

    private final Map<String, Ride> rides = new HashMap<>();

    public void save(Ride ride) {
        rides.put(ride.getId(), ride);
    }

    public Ride findById(String id) {
        return rides.get(id);
    }

    public List<Ride> findAll() {
        return new ArrayList<>(rides.values());
    }
}
