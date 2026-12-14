package com.bhumideole.movie_booking_system;

import com.bhumideole.movie_booking_system.model.Movie;
import com.bhumideole.movie_booking_system.service.BookingService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class MovieBookingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(MovieBookingSystemApplication.class, args);
	}

	@Bean
	CommandLineRunner initSampleData(BookingService bookingService) {
		return args -> {
			Movie movie = bookingService.addMovie(new Movie("Interstellar", "Sci-Fi", 169));
			bookingService.createShow(movie.getId(), "IMAX Screen 1", LocalDateTime.now().plusDays(1), 350.0, 10);
			System.out.println("✅ Sample data loaded: Interstellar (Show ID: 1) with 10 seats (A1-A10)!");
		};
	}
}