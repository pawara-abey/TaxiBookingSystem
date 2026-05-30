package com.taxibookingsystem.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("VERIFIED")
public class VerifiedReview extends Review {

    @Column(name = "verified_by")
    private String verifiedBy;

    public VerifiedReview() {}

    public VerifiedReview(String reviewId, String bookingId, String passengerName,
                          int rating, String comment, String verifiedBy) {
        super(reviewId, bookingId, passengerName, rating, comment, "APPROVED");
        this.verifiedBy = verifiedBy;
    }

    // Polymorphism — @Override
    @Override
    public String getStatus() {
        return "APPROVED (by " + verifiedBy + ")";
    }

    // Helper for Thymeleaf
    @Override
    public String getReviewType() { return "VERIFIED"; }

    public String getVerifiedBy()          { return verifiedBy; }
    public void setVerifiedBy(String v)    { this.verifiedBy = v; }
}
