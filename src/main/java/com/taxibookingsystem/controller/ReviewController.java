package com.taxibookingsystem.controller;

import com.taxibookingsystem.model.Review;
import com.taxibookingsystem.model.VerifiedReview;
import com.taxibookingsystem.service.ReviewService;
import com.taxibookingsystem.util.SessionManager;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/list")
    public String listReviews(HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        model.addAttribute("reviews", reviewService.getAllReviews());
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        model.addAttribute("isAdmin", SessionManager.isAdmin(session));
        return "review-list";
    }

    @GetMapping("/new")
    public String showAddForm(HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        return "review-add";
    }

    @PostMapping("/create")
    public String createReview(
            @RequestParam String bookingId,
            @RequestParam String passengerName,
            @RequestParam int rating,
            @RequestParam String comment,
            HttpSession session) {

        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        String id = "R" + System.currentTimeMillis();

        // Customer → PENDING standard Review
        // Admin → APPROVED VerifiedReview (Polymorphism)
        Review review;
        if (SessionManager.isAdmin(session)) {
            String adminName = SessionManager.getLoggedInUser(session).getUsername();
            review = new VerifiedReview(id, bookingId, passengerName, rating, comment, adminName);
        } else {
            review = new Review(id, bookingId, passengerName, rating, comment, "PENDING");
        }

        reviewService.createReview(review);
        return "redirect:/reviews/list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        model.addAttribute("review", reviewService.getReviewById(id));
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        return "review-edit";
    }

    @PostMapping("/update")
    public String updateReview(
            @RequestParam String reviewId,
            @RequestParam String comment,
            @RequestParam String status,
            @RequestParam(required = false) String verifiedBy,
            HttpSession session) {

        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";

        // If approving → save as VerifiedReview
        if ("APPROVED".equals(status) && verifiedBy != null && !verifiedBy.isEmpty()) {
            reviewService.approveAsVerified(reviewId, comment, verifiedBy);
        } else {
            reviewService.updateReview(reviewId, comment, status);
        }
        return "redirect:/reviews/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteReview(@PathVariable String id, HttpSession session) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        reviewService.deleteReview(id);
        return "redirect:/reviews/list";
    }
}
