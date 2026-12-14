package com.bhumideole.movie_booking_system.repository;

import com.bhumideole.movie_booking_system.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // Finds all tickets booked by a specific email address
    List<Booking> findByCustomerEmail(String customerEmail);
}