package gr.hua.greenride.repository;

import gr.hua.greenride.model.Ride;
import gr.hua.greenride.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {

    List<Ride> findByOriginAndDestinationAndDepartureTimeBetween(
            String origin,
            String destination,
            LocalDateTime from,
            LocalDateTime to
    );

    List<Ride> findByDriver(User driver);
}
