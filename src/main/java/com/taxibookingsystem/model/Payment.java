package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "payments")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "payment_type", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("STANDARD")
public class Payment {

    @Id
    @Column(name = "payment_id")
    private String paymentId;

    @Column(name = "booking_id", nullable = false)
    private String bookingId;

    @Column(name = "passenger_name", nullable = false)
    private String passengerName;

    @Column(name = "amount", nullable = false)
    private double amount;

    @Column(name = "method", nullable = false)
    private String method;

    @Column(name = "status", nullable = false)
    private String status;

    public Payment() {}

    public Payment(String paymentId, String bookingId, String passengerName,
                   double amount, String method, String status) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.amount = amount;
        this.method = method;
        this.status = status;
    }

    // Helper for Thymeleaf
    public String getPaymentType() { return "STANDARD"; }

    public String getPaymentId()     { return paymentId; }
    public String getBookingId()     { return bookingId; }
    public String getPassengerName() { return passengerName; }
    public double getAmount()        { return amount; }
    public String getMethod()        { return method; }
    public String getStatus()        { return status; }

    public void setPaymentId(String paymentId)         { this.paymentId = paymentId; }
    public void setBookingId(String bookingId)         { this.bookingId = bookingId; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public void setAmount(double amount)               { this.amount = amount; }
    public void setMethod(String method)               { this.method = method; }
    public void setStatus(String status)               { this.status = status; }
}
