package com.taxibookingsystem.controller;

import com.taxibookingsystem.model.Driver;
import com.taxibookingsystem.model.PremiumDriver;
import com.taxibookingsystem.service.DriverService;
import com.taxibookingsystem.util.SessionManager;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;

    @GetMapping("/list")
    public String listDrivers(HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        model.addAttribute("drivers", driverService.getAllDrivers());
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        return "driver-list";
    }

    @GetMapping("/new")
    public String showAddForm(HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        return "driver-add";
    }

    @PostMapping("/create")
    public String createDriver(
            @RequestParam String name,
            @RequestParam String phone,
            @RequestParam String licenseNumber,
            @RequestParam String status,
            @RequestParam(defaultValue = "STANDARD") String driverType,
            @RequestParam(required = false) String premVehicleType,
            @RequestParam(defaultValue = "0.0") double rating,
            HttpSession session) {

        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";

        String id = "D" + System.currentTimeMillis();
        Driver driver;

        if ("PREMIUM".equals(driverType)) {
            // Use PremiumDriver child class
            driver = new PremiumDriver(id, name, phone, licenseNumber, premVehicleType, rating);
        } else {
            // Use standard Driver parent class
            driver = new Driver(id, name, phone, licenseNumber, status);
        }

        driverService.createDriver(driver);
        return "redirect:/drivers/list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        model.addAttribute("driver", driverService.getDriverById(id));
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        return "driver-edit";
    }

    @PostMapping("/update")
    public String updateDriver(@RequestParam String driverId,
                               @RequestParam String phone,
                               @RequestParam String status,
                               HttpSession session) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        driverService.updateDriver(driverId, phone, status);
        return "redirect:/drivers/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteDriver(@PathVariable String id, HttpSession session) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        driverService.deleteDriver(id);
        return "redirect:/drivers/list";
    }
}
