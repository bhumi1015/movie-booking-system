package com.bhumideole.movie_booking_system.controller;

import com.bhumideole.movie_booking_system.model.*;
import com.bhumideole.movie_booking_system.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // 1. Add a new movie: POST /api/movies
    @PostMapping("/movies")
    public ResponseEntity<Movie> addMovie(@RequestBody Movie movie) {
        return new ResponseEntity<>(bookingService.addMovie(movie), HttpStatus.CREATED);
    }

    // 2. Get all movies: GET /api/movies
    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return bookingService.getAllMovies();
    }

    // 3. Create a show with seats: POST /api/shows
    @PostMapping("/shows")
    public ResponseEntity<Show> createShow(@RequestBody Map<String, Object> payload) {
        Long movieId = Long.valueOf(payload.get("movieId").toString());
        String screenName = payload.get("screenName").toString();
        LocalDateTime showTime = LocalDateTime.parse(payload.get("showTime").toString());
        double ticketPrice = Double.parseDouble(payload.get("ticketPrice").toString());
        int totalSeats = Integer.parseInt(payload.get("totalSeats").toString());

        Show show = bookingService.createShow(movieId, screenName, showTime, ticketPrice, totalSeats);
        return new ResponseEntity<>(show, HttpStatus.CREATED);
    }

    // 4. Get shows for a movie: GET /api/movies/{movieId}/shows
    @GetMapping("/movies/{movieId}/shows")
    public List<Show> getShowsByMovie(@PathVariable Long movieId) {
        return bookingService.getShowsByMovie(movieId);
    }

    // 5. Get available seats for a show: GET /api/shows/{showId}/seats
    @GetMapping("/shows/{showId}/seats")
    public List<Seat> getAvailableSeats(@PathVariable Long showId) {
        return bookingService.getAvailableSeats(showId);
    }

    // 6. Book a seat: POST /api/bookings
    @PostMapping("/bookings")
    public ResponseEntity<?> bookSeat(@RequestBody Map<String, Object> payload) {
        try {
            Long seatId = Long.valueOf(payload.get("seatId").toString());
            String customerName = payload.get("customerName").toString();
            String customerEmail = payload.get("customerEmail").toString();

            Booking booking = bookingService.bookSeat(seatId, customerName, customerEmail);
            return new ResponseEntity<>(booking, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            // Returns HTTP 409 Conflict if the seat is already booked or locked by another user
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
        }
    }

    // 7. Get bookings by customer email: GET /api/bookings?email=user@example.com
    @GetMapping("/bookings")
    public List<Booking> getBookingsByEmail(@RequestParam String email) {
        return bookingService.getBookingsByEmail(email);
    }
}