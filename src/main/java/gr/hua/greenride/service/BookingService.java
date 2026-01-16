package gr.hua.greenride.service;

import gr.hua.greenride.model.Booking;
import gr.hua.greenride.model.Ride;
import gr.hua.greenride.model.User;
import gr.hua.greenride.repository.BookingRepository;
import gr.hua.greenride.repository.RideRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RideRepository rideRepository;

    public BookingService(BookingRepository bookingRepository, RideRepository rideRepository) {
        this.bookingRepository = bookingRepository;
        this.rideRepository = rideRepository;
    }

    public List<Booking> getMyBookings(User passenger) {
        return bookingRepository.findByPassenger(passenger);
    }

    @Transactional
    public void bookSeat(Long rideId, User passenger) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new IllegalArgumentException("Ride not found"));

        if (bookingRepository.existsByRideIdAndPassengerIdAndStatus(
                rideId, passenger.getId(), Booking.Status.ACTIVE
        )) {
            throw new IllegalStateException("You already booked this ride.");
        }

        if (ride.getAvailableSeats() <= 0) {
            throw new IllegalStateException("No available seats.");
        }

        ride.setAvailableSeats(ride.getAvailableSeats() - 1);
        rideRepository.save(ride);

        Booking booking = new Booking();
        booking.setRide(ride);
        booking.setPassenger(passenger);
        booking.setStatus(Booking.Status.ACTIVE);
        booking.setCreatedAt(LocalDateTime.now());

        bookingRepository.save(booking);
    }

    @Transactional
    public void cancelBooking(Long bookingId, User passenger) {
        Booking booking = bookingRepository.findByIdAndPassenger(bookingId, passenger)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        if (booking.getStatus() == Booking.Status.CANCELLED) {
            return;
        }

        booking.setStatus(Booking.Status.CANCELLED);
        bookingRepository.save(booking);

        Ride ride = booking.getRide();
        ride.setAvailableSeats(ride.getAvailableSeats() + 1);
        rideRepository.save(ride);
    }
}
