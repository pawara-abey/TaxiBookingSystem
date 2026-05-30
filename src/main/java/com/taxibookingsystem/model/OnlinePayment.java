package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("ONLINE")
public class OnlinePayment extends Payment {

    @Column(name = "transaction_id")
    private String transactionId;

    public OnlinePayment() {}

    public OnlinePayment(String paymentId, String bookingId, String passengerName,
                         double amount, String transactionId) {
        super(paymentId, bookingId, passengerName, amount, "ONLINE", "PENDING");
        this.transactionId = transactionId;
    }

    // Polymorphism — @Override
    @Override
    public String getMethod() {
        return "ONLINE (TXN: " + transactionId + ")";
    }

    // Helper for Thymeleaf
    @Override
    public String getPaymentType() { return "ONLINE"; }

    public String getTransactionId()           { return transactionId; }
    public void setTransactionId(String t)     { this.transactionId = t; }
}
