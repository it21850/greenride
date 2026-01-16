package gr.hua.greenride.repository;

import gr.hua.greenride.model.Booking;
import gr.hua.greenride.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByPassenger(User passenger);

    Optional<Booking> findByIdAndPassenger(Long id, User passenger);

    boolean existsByRideIdAndPassengerId(Long rideId, Long passengerId);

    boolean existsByRideIdAndPassengerIdAndStatus(Long rideId, Long passengerId, Booking.Status status);
}
