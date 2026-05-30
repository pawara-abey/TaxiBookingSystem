package com.taxibookingsystem.service;

import com.taxibookingsystem.model.Driver;
import com.taxibookingsystem.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    public void createDriver(Driver driver) {
        driverRepository.save(driver);
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver getDriverById(String driverId) {
        return driverRepository.findById(driverId).orElse(null);
    }

    public void updateDriver(String driverId, String phone, String status) {
        Driver driver = getDriverById(driverId);
        if (driver != null) {
            driver.setPhone(phone);
            driver.setStatus(status);
            driverRepository.save(driver);
        }
    }

    public void deleteDriver(String driverId) {
        driverRepository.deleteById(driverId);
    }
}
