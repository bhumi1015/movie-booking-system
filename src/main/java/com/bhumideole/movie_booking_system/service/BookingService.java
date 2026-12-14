package com.bhumideole.movie_booking_system.service;

import com.bhumideole.movie_booking_system.model.*;
import com.bhumideole.movie_booking_system.repository.*;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;
    private final SeatRepository seatRepository;
    private final BookingRepository bookingRepository;

    // Constructor Injection: Spring automatically plugs in all 4 repositories
    public BookingService(MovieRepository movieRepository,
                          ShowRepository showRepository,
                          SeatRepository seatRepository,
                          BookingRepository bookingRepository) {
        this.movieRepository = movieRepository;
        this.showRepository = showRepository;
        this.seatRepository = seatRepository;
        this.bookingRepository = bookingRepository;
    }

    // 1. Add a new movie
    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    // 2. Get all movies
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // 3. Create a show AND automatically generate seats (e.g., A1 to A10)
    @Transactional
    public Show createShow(Long movieId, String screenName, LocalDateTime showTime, double ticketPrice, int totalSeats) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found with ID: " + movieId));

        Show show = new Show(movie, screenName, showTime, ticketPrice);
        Show savedShow = showRepository.save(show);

        // Java loop to generate seats A1, A2, A3...
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= totalSeats; i++) {
            seats.add(new Seat(savedShow, "A" + i));
        }
        seatRepository.saveAll(seats);

        return savedShow;
    }

    // 4. Get all shows for a movie
    public List<Show> getShowsByMovie(Long movieId) {
        return showRepository.findByMovieId(movieId);
    }

    // 5. Get only available (unbooked) seats for a show
    public List<Seat> getAvailableSeats(Long showId) {
        return seatRepository.findByShowIdAndIsBookedFalse(showId);
    }

    // 6. Book a seat with concurrency protection (Prevents Double-Booking!)
    @Transactional
    public Booking bookSeat(Long seatId, String customerName, String customerEmail) {
        try {
            Seat seat = seatRepository.findById(seatId)
                    .orElseThrow(() -> new RuntimeException("Seat not found with ID: " + seatId));

            // Check if already booked
            if (seat.isBooked()) {
                throw new RuntimeException("Seat " + seat.getSeatNumber() + " is already booked!");
            }

            // Mark seat as booked and save (triggers @Version check in database)
            seat.setBooked(true);
            seatRepository.save(seat);

            // Create and save the booking record
            double price = seat.getShow().getTicketPrice();
            Booking booking = new Booking(customerName, customerEmail, seat, price);
            return bookingRepository.save(booking);

        } catch (ObjectOptimisticLockingFailureException e) {
            // Caught if two requests hit the exact same seat at the exact same millisecond
            throw new RuntimeException("Conflict: Another user just booked this seat! Please choose another seat.");
        }
    }

    // 7. Get booking history for a customer
    public List<Booking> getBookingsByEmail(String email) {
        return bookingRepository.findByCustomerEmail(email);
    }
}