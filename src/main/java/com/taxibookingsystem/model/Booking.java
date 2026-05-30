package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "booking_type", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("STANDARD")
public class Booking {

    @Id
    @Column(name = "booking_id")
    private String bookingId;

    @Column(name = "passenger_name", nullable = false)
    private String passengerName;

    @Column(name = "pickup_location", nullable = false)
    private String pickupLocation;

    @Column(name = "drop_location", nullable = false)
    private String dropLocation;

    @Column(name = "status", nullable = false)
    private String status;

    @Column(name = "fare")
    private double fare;

    public Booking() {}

    public Booking(String bookingId, String passengerName,
                   String pickupLocation, String dropLocation) {
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.status = "PENDING";
        this.fare = 0.0;
    }

    // Polymorphism — override in PremiumBooking
    public double calculateFare(double distanceKm) {
        return distanceKm * 50; // Rs.50 per km
    }

    // Helper for Thymeleaf — show type in UI
    public String getBookingType() {
        return "STANDARD";
    }

    public String getBookingId()      { return bookingId; }
    public String getPassengerName()  { return passengerName; }
    public String getPickupLocation() { return pickupLocation; }
    public String getDropLocation()   { return dropLocation; }
    public String getStatus()         { return status; }
    public double getFare()           { return fare; }

    public void setBookingId(String bookingId)           { this.bookingId = bookingId; }
    public void setPassengerName(String passengerName)   { this.passengerName = passengerName; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }
    public void setDropLocation(String dropLocation)     { this.dropLocation = dropLocation; }
    public void setStatus(String status)                 { this.status = status; }
    public void setFare(double fare)                     { this.fare = fare; }
}
