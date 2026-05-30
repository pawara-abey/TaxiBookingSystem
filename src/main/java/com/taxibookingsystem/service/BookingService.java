package com.taxibookingsystem.service;

import com.taxibookingsystem.model.Booking;
import com.taxibookingsystem.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // CREATE
    public void createBooking(Booking booking) {
        bookingRepository.save(booking);
    }

    // READ all
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // READ by ID
    public Booking getBookingById(String bookingId) {
        return bookingRepository.findById(bookingId).orElse(null);
    }

    // UPDATE status
    public void updateBookingStatus(String bookingId, String newStatus) {
        Booking booking = getBookingById(bookingId);
        if (booking != null) {
            booking.setStatus(newStatus);
            bookingRepository.save(booking);
        }
    }

    // DELETE
    public void deleteBooking(String bookingId) {
        bookingRepository.deleteById(bookingId);
    }
}
