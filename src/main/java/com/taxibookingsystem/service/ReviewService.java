package com.taxibookingsystem.service;

import com.taxibookingsystem.model.Review;
import com.taxibookingsystem.model.VerifiedReview;
import com.taxibookingsystem.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    public void createReview(Review review) {
        reviewRepository.save(review);
    }

    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public Review getReviewById(String reviewId) {
        return reviewRepository.findById(reviewId).orElse(null);
    }

    public void updateReview(String reviewId, String comment, String status) {
        Review review = getReviewById(reviewId);
        if (review != null) {
            review.setComment(comment);
            review.setStatus(status);
            reviewRepository.save(review);
        }
    }

    // Admin ලෙස approve කරනකොට VerifiedReview ලෙස save
    public void approveAsVerified(String reviewId, String comment, String verifiedBy) {
        Review old = getReviewById(reviewId);
        if (old != null) {
            // VerifiedReview child class create
            VerifiedReview vr = new VerifiedReview(
                    old.getReviewId(),
                    old.getBookingId(),
                    old.getPassengerName(),
                    old.getRating(),
                    comment,
                    verifiedBy
            );
            reviewRepository.save(vr);
        }
    }

    public void deleteReview(String reviewId) {
        reviewRepository.deleteById(reviewId);
    }
}
