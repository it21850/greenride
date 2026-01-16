package gr.hua.greenride.api;

import gr.hua.greenride.dto.RideForm;
import gr.hua.greenride.model.Ride;
import gr.hua.greenride.model.User;
import gr.hua.greenride.repository.UserRepository;
import gr.hua.greenride.service.RideService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/rides")
public class RideApiController {

    private final RideService rideService;
    private final UserRepository userRepository;

    public RideApiController(RideService rideService, UserRepository userRepository) {
        this.rideService = rideService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.findAllRides();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ride> getRide(@PathVariable Long id) {
        return rideService.findAllRides().stream()
                .filter(r -> r.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Ride> createRide(@RequestBody RideForm form) {

        User driver = userRepository.findByUsername("driver1")
                .orElseThrow(() -> new RuntimeException("Driver user not found"));

        LocalDateTime departureDateTime = LocalDateTime.of(
                form.getDepartureDate(),
                form.getDepartureTime()
        );

        Ride ride = rideService.createRide(
                form.getOrigin(),
                form.getDestination(),
                departureDateTime,
                form.getTotalSeats(),
                driver
        );

        return ResponseEntity.ok(ride);
    }
}
