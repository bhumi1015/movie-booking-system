package com.bhumideole.movie_booking_system.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "shows")
public class Show {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne // Many shows can belong to one Movie
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    private String screenName;
    private LocalDateTime showTime;
    private double ticketPrice;

    public Show() {}

    public Show(Movie movie, String screenName, LocalDateTime showTime, double ticketPrice) {
        this.movie = movie;
        this.screenName = screenName;
        this.showTime = showTime;
        this.ticketPrice = ticketPrice;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }

    public String getScreenName() { return screenName; }
    public void setScreenName(String screenName) { this.screenName = screenName; }

    public LocalDateTime getShowTime() { return showTime; }
    public void setShowTime(LocalDateTime showTime) { this.showTime = showTime; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }
}