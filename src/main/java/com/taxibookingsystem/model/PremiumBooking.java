package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("PREMIUM")
public class PremiumBooking extends Booking {

    @Column(name = "vehicle_type_prem")
    private String vehicleType;

    @Column(name = "airport_pickup")
    private boolean airportPickup;

    public PremiumBooking() {}

    public PremiumBooking(String bookingId, String passengerName,
                          String pickupLocation, String dropLocation,
                          String vehicleType, boolean airportPickup) {
        super(bookingId, passengerName, pickupLocation, dropLocation);
        this.vehicleType = vehicleType;
        this.airportPickup = airportPickup;
    }

    // Polymorphism — @Override Rs.100/km + airport fee
    @Override
    public double calculateFare(double distanceKm) {
        double base = distanceKm * 100;
        if (airportPickup) base += 500;
        return base;
    }

    // Helper for Thymeleaf
    @Override
    public String getBookingType() {
        return "PREMIUM";
    }

    public String getVehicleType()     { return vehicleType; }
    public boolean isAirportPickup()   { return airportPickup; }
    public void setVehicleType(String vehicleType)       { this.vehicleType = vehicleType; }
    public void setAirportPickup(boolean airportPickup)  { this.airportPickup = airportPickup; }
}
