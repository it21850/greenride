package gr.hua.greenride.service;

import gr.hua.greenride.model.Ride;
import gr.hua.greenride.model.User;
import gr.hua.greenride.repository.RideRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RideService {

    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    public List<Ride> findAllRides() {
        return rideRepository.findAll();
    }

    public Ride createRide(String origin,
                           String destination,
                           LocalDateTime departureTime,
                           int totalSeats,
                           User driver) {

        Ride ride = new Ride();
        ride.setOrigin(origin);
        ride.setDestination(destination);
        ride.setDepartureTime(departureTime);
        ride.setTotalSeats(totalSeats);
        ride.setAvailableSeats(totalSeats);
        ride.setDriver(driver);

        return rideRepository.save(ride);
    }
}
