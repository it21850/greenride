package gr.hua.greenride.controller;

import gr.hua.greenride.model.User;
import gr.hua.greenride.repository.UserRepository;
import gr.hua.greenride.service.BookingService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final UserRepository userRepository;

    public BookingController(BookingService bookingService, UserRepository userRepository) {
        this.bookingService = bookingService;
        this.userRepository = userRepository;
    }

    // Λίστα κρατήσεων του χρήστη
    @GetMapping("/my")
    public String myBookings(Authentication authentication, Model model) {
        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found: " + authentication.getName()));

        model.addAttribute("bookings", bookingService.getMyBookings(user));
        return "bookings/my";
    }

    // Κράτηση θέσης σε ride
    @PostMapping("/ride/{rideId}")
    public String bookRide(@PathVariable Long rideId,
                           Authentication authentication,
                           RedirectAttributes ra) {

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found: " + authentication.getName()));

        try {
            bookingService.bookSeat(rideId, user);
            ra.addFlashAttribute("success", "✅ Η κράτηση ολοκληρώθηκε.");
        } catch (RuntimeException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/rides";
    }

    // Ακύρωση κράτησης
    @PostMapping("/{bookingId}/cancel")
    public String cancelBooking(@PathVariable Long bookingId,
                                Authentication authentication,
                                RedirectAttributes ra) {

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found: " + authentication.getName()));

        try {
            bookingService.cancelBooking(bookingId, user);
            ra.addFlashAttribute("success", "✅ Η κράτηση ακυρώθηκε.");
        } catch (RuntimeException ex) {
            ra.addFlashAttribute("error", ex.getMessage());
        }

        return "redirect:/bookings/my";
    }
}
