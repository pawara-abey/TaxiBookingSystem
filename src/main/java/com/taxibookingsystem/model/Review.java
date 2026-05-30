package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "review_type", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("STANDARD")
public class Review {

    @Id
    @Column(name = "review_id")
    private String reviewId;

    @Column(name = "booking_id", nullable = false)
    private String bookingId;

    @Column(name = "passenger_name", nullable = false)
    private String passengerName;

    @Column(name = "rating", nullable = false)
    private int rating;

    @Column(name = "comment", columnDefinition = "TEXT")
    private String comment;

    @Column(name = "status", nullable = false)
    private String status;

    public Review() {}

    public Review(String reviewId, String bookingId, String passengerName,
                  int rating, String comment, String status) {
        this.reviewId = reviewId;
        this.bookingId = bookingId;
        this.passengerName = passengerName;
        this.rating = rating;
        this.comment = comment;
        this.status = status;
    }

    // Helper for Thymeleaf
    public String getReviewType() { return "STANDARD"; }

    public String getReviewId()      { return reviewId; }
    public String getBookingId()     { return bookingId; }
    public String getPassengerName() { return passengerName; }
    public int getRating()           { return rating; }
    public String getComment()       { return comment; }
    public String getStatus()        { return status; }

    public void setReviewId(String reviewId)           { this.reviewId = reviewId; }
    public void setBookingId(String bookingId)         { this.bookingId = bookingId; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public void setRating(int rating)                  { this.rating = rating; }
    public void setComment(String comment)             { this.comment = comment; }
    public void setStatus(String status)               { this.status = status; }
}
