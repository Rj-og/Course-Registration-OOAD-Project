package com.ooad.registration.controller;

import com.ooad.registration.model.User;
import com.ooad.registration.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

/**
 * Controller for authentication (login, register, logout).
 *
 * Design Pattern: MVC (Architectural) — this is the Controller in MVC,
 * handling HTTP requests and delegating to services.
 *
 * Design Principle: SRP — Only handles authentication-related requests.
 */
@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String home(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user != null) {
            return redirectToDashboard(user);
        }
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage(Model model) {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        Optional<User> userOpt = userService.login(email, password);

        if (userOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Invalid email or password");
            return "redirect:/login";
        }

        User user = userOpt.get();
        session.setAttribute("loggedInUser", user);
        return redirectToDashboard(user);
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String name,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam String role,
                           RedirectAttributes redirectAttributes) {
        try {
            userService.register(name, email, password, role);
            redirectAttributes.addFlashAttribute("success", "Registration successful! Please login.");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    private String redirectToDashboard(User user) {
        switch (user.getRole()) {
            case "STUDENT":    return "redirect:/student/dashboard";
            case "INSTRUCTOR": return "redirect:/instructor/dashboard";
            case "ADMIN":      return "redirect:/admin/dashboard";
            default:           return "redirect:/login";
        }
    }
}
