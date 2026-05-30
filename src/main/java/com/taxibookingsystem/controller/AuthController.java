package com.taxibookingsystem.controller;

import com.taxibookingsystem.model.User;
import com.taxibookingsystem.service.UserService;
import com.taxibookingsystem.util.SessionManager;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String showLoginPage(HttpSession session) {
        if (SessionManager.isLoggedIn(session)) {
            return SessionManager.isAdmin(session)
                    ? "redirect:/admin/dashboard"
                    : "redirect:/customer/dashboard";
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session, Model model) {

        // JPA ලෙස database ලෙස check
        User foundUser = userService.findByUsernameAndPassword(username, password);

        if (foundUser != null) {
            SessionManager.setLoggedInUser(session, foundUser);
            return foundUser.getRole().equals("ADMIN")
                    ? "redirect:/admin/dashboard"
                    : "redirect:/customer/dashboard";
        } else {
            model.addAttribute("error", "Invalid username or password!");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        SessionManager.logout(session);
        return "redirect:/login";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        if (!SessionManager.isAdmin(session)) return "redirect:/customer/dashboard";
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        return "admin-dashboard";
    }

    @GetMapping("/customer/dashboard")
    public String customerDashboard(HttpSession session, Model model) {
        if (!SessionManager.isLoggedIn(session)) return "redirect:/login";
        model.addAttribute("user", SessionManager.getLoggedInUser(session));
        return "customer-dashboard";
    }

    @GetMapping("/")
    public String home(HttpSession session) {
        if (SessionManager.isLoggedIn(session)) {
            return SessionManager.isAdmin(session)
                    ? "redirect:/admin/dashboard"
                    : "redirect:/customer/dashboard";
        }
        return "redirect:/login";
    }
}
