package gr.hua.greenride.controller;

import gr.hua.greenride.dto.RideForm;
import gr.hua.greenride.model.User;
import gr.hua.greenride.repository.UserRepository;
import gr.hua.greenride.service.BookingService;
import gr.hua.greenride.service.RideService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/rides")
public class RideController {

    private final RideService rideService;
    private final UserRepository userRepository;
    private final BookingService bookingService;

    public RideController(RideService rideService, UserRepository userRepository, BookingService bookingService) {
        this.rideService = rideService;
        this.userRepository = userRepository;
        this.bookingService = bookingService;
    }

    @GetMapping
    public String listRides(Model model) {
        model.addAttribute("rides", rideService.findAllRides());
        return "rides/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("rideForm", new RideForm());
        return "rides/new";
    }

    @PostMapping
    public String createRide(@ModelAttribute("rideForm") RideForm form) {

        User driver = userRepository.findByUsername("driver1")
                .orElseThrow(() -> new RuntimeException("Driver user not found"));

        LocalDateTime departureDateTime = LocalDateTime.of(
                form.getDepartureDate(),
                form.getDepartureTime()
        );

        rideService.createRide(
                form.getOrigin(),
                form.getDestination(),
                departureDateTime,
                form.getTotalSeats(),
                driver
        );

        return "redirect:/rides";
    }

    @PostMapping("/{id}/book")
    public String bookRide(@PathVariable("id") Long rideId,
                           org.springframework.security.core.Authentication authentication) {

        User passenger = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Passenger user not found: " + authentication.getName()));

        bookingService.bookSeat(rideId, passenger);

        return "redirect:/rides";
    }
}
