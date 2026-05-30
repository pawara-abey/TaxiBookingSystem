package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("LUXURY")
public class LuxuryVehicle extends Vehicle {

    @Column(name = "amenities")
    private String amenities; // e.g. WIFI, AC, TV

    public LuxuryVehicle() {}

    public LuxuryVehicle(String vehicleId, String plateNumber, String brand,
                         String model, String amenities) {
        super(vehicleId, plateNumber, brand, model, "SUV", "AVAILABLE");
        this.amenities = amenities;
    }

    // Polymorphism — @Override
    @Override
    public String getType() {
        return "LUXURY SUV (" + amenities + ")";
    }

    // Helper for Thymeleaf
    @Override
    public String getVehicleCategory() { return "LUXURY"; }

    public String getAmenities()           { return amenities; }
    public void setAmenities(String a)     { this.amenities = a; }
}
