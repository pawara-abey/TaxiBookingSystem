package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "vehicle_category", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("STANDARD")
public class Vehicle {

    @Id
    @Column(name = "vehicle_id")
    private String vehicleId;

    @Column(name = "plate_number", nullable = false, unique = true)
    private String plateNumber;

    @Column(name = "brand", nullable = false)
    private String brand;

    @Column(name = "model", nullable = false)
    private String model;

    @Column(name = "type", nullable = false)
    private String type;

    @Column(name = "status", nullable = false)
    private String status;

    public Vehicle() {}

    public Vehicle(String vehicleId, String plateNumber, String brand,
                   String model, String type, String status) {
        this.vehicleId = vehicleId;
        this.plateNumber = plateNumber;
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.status = status;
    }

    // Helper for Thymeleaf
    public String getVehicleCategory() { return "STANDARD"; }

    public String getVehicleId()   { return vehicleId; }
    public String getPlateNumber() { return plateNumber; }
    public String getBrand()       { return brand; }
    public String getModel()       { return model; }
    public String getType()        { return type; }
    public String getStatus()      { return status; }

    public void setVehicleId(String vehicleId)     { this.vehicleId = vehicleId; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
    public void setBrand(String brand)             { this.brand = brand; }
    public void setModel(String model)             { this.model = model; }
    public void setType(String type)               { this.type = type; }
    public void setStatus(String status)           { this.status = status; }
}
