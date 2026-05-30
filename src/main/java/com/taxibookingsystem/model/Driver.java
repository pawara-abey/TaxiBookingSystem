package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "drivers")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "driver_type", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("STANDARD")
public class Driver {

    @Id
    @Column(name = "driver_id")
    private String driverId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "phone", nullable = false)
    private String phone;

    @Column(name = "license_number", nullable = false)
    private String licenseNumber;

    @Column(name = "status", nullable = false)
    private String status;

    public Driver() {}

    public Driver(String driverId, String name, String phone,
                  String licenseNumber, String status) {
        this.driverId = driverId;
        this.name = name;
        this.phone = phone;
        this.licenseNumber = licenseNumber;
        this.status = status;
    }

    // Helper for Thymeleaf
    public String getDriverType() { return "STANDARD"; }

    public String getDriverId()      { return driverId; }
    public String getName()          { return name; }
    public String getPhone()         { return phone; }
    public String getLicenseNumber() { return licenseNumber; }
    public String getStatus()        { return status; }

    public void setDriverId(String driverId)           { this.driverId = driverId; }
    public void setName(String name)                   { this.name = name; }
    public void setPhone(String phone)                 { this.phone = phone; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public void setStatus(String status)               { this.status = status; }
}
