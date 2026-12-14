package com.bhumideole.movie_booking_system.repository;

import com.bhumideole.movie_booking_system.model.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ShowRepository extends JpaRepository<Show, Long> {
    // Spring automatically turns this method name into: SELECT * FROM shows WHERE movie_id = ?
    List<Show> findByMovieId(Long movieId);
}