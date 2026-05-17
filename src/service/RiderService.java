package service;

import model.Rider;
import repository.RiderRepository;

public class RiderService {

    private final RiderRepository riderRepository;

    public RiderService(RiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }

    public void registerRider(String id,
                              String name,
                              String location) {

        Rider rider = new Rider(id, name, location);
        riderRepository.save(rider);
    }

    public Rider getRiderById(String id) {
        return riderRepository.findById(id);
    }
}
