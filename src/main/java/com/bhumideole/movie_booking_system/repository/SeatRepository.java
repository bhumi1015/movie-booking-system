package com.bhumideole.movie_booking_system.repository;

import com.bhumideole.movie_booking_system.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    // Finds all seats for a specific show
    List<Seat> findByShowId(Long showId);

    // Finds only unbooked seats (isBooked = false) for a specific show
    List<Seat> findByShowIdAndIsBookedFalse(Long showId);
}
