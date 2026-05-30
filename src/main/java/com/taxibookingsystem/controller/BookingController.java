package com.taxibookingsystem.controller;

import com.taxibookingsystem.model.Booking;
import com.taxibookingsystem.model.PremiumBooking;
import com.taxibookingsystem.service.BookingService;
import com.taxibookingsystem.util.SessionManager;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @GetMapping("/list")
    public String listBookings(HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        model.addAttribute("bookings", bookingService.getAllBookings());
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        model.addAttribute("isAdmin", SessionManager.isAdmin(session));
        return "booking-list";
    }

    @GetMapping("/new")
    public String showBookingForm(HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        return "book-ride";
    }

    @PostMapping("/create")
    public String createBooking(
            @RequestParam String passengerName,
            @RequestParam String pickupLocation,
            @RequestParam String dropLocation,
            @RequestParam(defaultValue = "STANDARD") String bookingType,
            @RequestParam(required = false) String premVehicleType,
            @RequestParam(defaultValue = "false") boolean airportPickup,
            @RequestParam(defaultValue = "0") double distanceKm,
            HttpSession session) {

        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        String id = "B" + System.currentTimeMillis();
        Booking booking;

        if ("PREMIUM".equals(bookingType)) {
            // Use PremiumBooking child class
            PremiumBooking pb = new PremiumBooking(id, passengerName, pickupLocation,
                    dropLocation, premVehicleType, airportPickup);
            pb.setFare(pb.calculateFare(distanceKm)); // Rs.100/km + airport fee
            booking = pb;
        } else {
            // Use standard Booking parent class
            booking = new Booking(id, passengerName, pickupLocation, dropLocation);
            booking.setFare(booking.calculateFare(distanceKm)); // Rs.50/km
        }

        bookingService.createBooking(booking);
        return "redirect:/bookings/list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        model.addAttribute("booking", bookingService.getBookingById(id));
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        return "update-booking";
    }

    @PostMapping("/update")
    public String updateBooking(@RequestParam String bookingId,
                                @RequestParam String status,
                                HttpSession session) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        bookingService.updateBookingStatus(bookingId, status);
        return "redirect:/bookings/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteBooking(@PathVariable String id, HttpSession session) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        bookingService.deleteBooking(id);
        return "redirect:/bookings/list";
    }
}
