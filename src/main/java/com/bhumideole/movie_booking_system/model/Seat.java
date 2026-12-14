package com.bhumideole.movie_booking_system.model;

import jakarta.persistence.*;

@Entity
@Table(name = "seats")
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne // Many seats belong to one Show
    @JoinColumn(name = "show_id", nullable = false)
    private Show show;

    private String seatNumber; // e.g., "A1", "A2"
    private boolean isBooked = false;

    @Version // Prevents two users from booking the same seat at the exact same time!
    private Long version;

    public Seat() {}

    public Seat(Show show, String seatNumber) {
        this.show = show;
        this.seatNumber = seatNumber;
        this.isBooked = false;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Show getShow() { return show; }
    public void setShow(Show show) { this.show = show; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public boolean isBooked() { return isBooked; }
    public void setBooked(boolean booked) { isBooked = booked; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}