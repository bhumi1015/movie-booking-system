package com.bhumideole.movie_booking_system.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String customerEmail;

    @OneToOne // One booking is tied to one specific seat
    @JoinColumn(name = "seat_id", nullable = false, unique = true)
    private Seat seat;

    private LocalDateTime bookingTime;
    private double amountPaid;

    public Booking() {}

    public Booking(String customerName, String customerEmail, Seat seat, double amountPaid) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.seat = seat;
        this.bookingTime = LocalDateTime.now();
        this.amountPaid = amountPaid;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public Seat getSeat() { return seat; }
    public void setSeat(Seat seat) { this.seat = seat; }

    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    public double getAmountPaid() { return amountPaid; }
    public void setAmountPaid(double amountPaid) { this.amountPaid = amountPaid; }
}