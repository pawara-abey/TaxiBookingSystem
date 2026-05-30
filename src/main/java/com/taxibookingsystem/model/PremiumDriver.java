package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("PREMIUM")
public class PremiumDriver extends Driver {

    @Column(name = "prem_vehicle_type")
    private String vehicleType;

    @Column(name = "rating")
    private double rating;

    public PremiumDriver() {}

    public PremiumDriver(String driverId, String name, String phone,
                         String licenseNumber, String vehicleType, double rating) {
        super(driverId, name, phone, licenseNumber, "AVAILABLE");
        this.vehicleType = vehicleType;
        this.rating = rating;
    }

    // Polymorphism — @Override
    @Override
    public String getStatus() {
        return super.getStatus() + " (" + vehicleType + " | ⭐" + rating + ")";
    }

    // Helper for Thymeleaf
    @Override
    public String getDriverType() { return "PREMIUM"; }

    public String getVehicleType()             { return vehicleType; }
    public double getRating()                  { return rating; }
    public void setVehicleType(String v)       { this.vehicleType = v; }
    public void setRating(double r)            { this.rating = r; }
}
