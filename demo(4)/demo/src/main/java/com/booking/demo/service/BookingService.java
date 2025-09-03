package com.booking.demo.service;

import com.booking.demo.dto.BookingDto;
import com.booking.demo.entity.Booking;
import com.booking.demo.entity.BookingStatus;
import com.booking.demo.entity.Show;
import com.booking.demo.entity.User;
import com.booking.demo.repository.BookingRepository;
import com.booking.demo.repository.ShowRepository;
import com.booking.demo.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Create booking with validations
    public Booking createBooking(BookingDto bookingDto) {
        Show show = showRepository.findById(bookingDto.getShowId())
                .orElseThrow(() -> new RuntimeException("Show not found"));

        if (!isSeatsAvailable(show.getId(), bookingDto.getNumberOfSeats())) {
            throw new RuntimeException("Not enough seats available");
        }

        if (bookingDto.getSeatNumbers().size() != bookingDto.getNumberOfSeats()) {
            throw new RuntimeException("Seat numbers and number of seats must match");
        }

        validateDuplicateSeats(show, bookingDto.getSeatNumbers());

        User user = userRepository.findById(bookingDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setShow(show);
        booking.setNumberOfSeats(bookingDto.getNumberOfSeats());
        booking.setSeatNumbers(bookingDto.getSeatNumbers());
        booking.setPrice(calculateTotalAmount(show.getPrice(), bookingDto.getNumberOfSeats()));
        booking.setBookingTime(LocalDateTime.now());
        booking.setBookingStatus(BookingStatus.PENDING);

        return bookingRepository.save(booking);
    }

    // ✅ Check seat availability
    private boolean isSeatsAvailable(Long showId, Integer requestedSeats) {
        Show show = showRepository.findById(showId)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        int bookedSeats = show.getBookings().stream()
                .filter(b -> b.getBookingStatus() != BookingStatus.CANCELLED)
                .mapToInt(Booking::getNumberOfSeats)
                .sum();

        return (show.getTheater().getCapacity() - bookedSeats) >= requestedSeats;
    }

    // ✅ Validate duplicate seat numbers
    private void validateDuplicateSeats(Show show, List<String> seatNumbers) {
        Set<String> occupiedSeats = show.getBookings().stream()
                .filter(b -> b.getBookingStatus() != BookingStatus.CANCELLED)
                .flatMap(b -> b.getSeatNumbers().stream())
                .collect(Collectors.toSet());

        List<String> duplicates = seatNumbers.stream()
                .filter(occupiedSeats::contains)
                .toList();

        if (!duplicates.isEmpty()) {
            throw new RuntimeException("Seats already booked: " + duplicates);
        }
    }

    // ✅ Price calculation
    private Double calculateTotalAmount(Double pricePerSeat, Integer seats) {
        return pricePerSeat * seats;
    }

    // ✅ Get user bookings
    public List<Booking> getUserBookings(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    // ✅ Get show bookings
    public List<Booking> getShowBookings(Long showId) {
        return bookingRepository.findByShowId(showId);
    }

    // ✅ Confirm booking (payment simulation)
    public Booking confirmBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (booking.getBookingStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Booking is not in pending state");
        }

        booking.setBookingStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }

    // ✅ Cancel booking (with 2-hour rule)
    public Booking cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        LocalDateTime showtime = booking.getShow().getShowTime();
        LocalDateTime deadline = showtime.minusHours(2);

        if (LocalDateTime.now().isAfter(deadline)) {
            throw new RuntimeException("Cannot cancel booking within 2 hours of showtime");
        }

        if (booking.getBookingStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking already cancelled");
        }

        booking.setBookingStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }

    // ✅ Get bookings by status
    public List<Booking> getBookingsByStatus(BookingStatus status) {
        return bookingRepository.findByBookingStatus(status);
    }
}
