package com.ooad.registration.controller;

import com.ooad.registration.facade.RegistrationFacade;
import com.ooad.registration.model.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller for Admin operations.
 *
 * Design Principle: SRP — Only handles admin-related requests.
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final RegistrationFacade facade;

    public AdminController(RegistrationFacade facade) {
        this.facade = facade;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Admin admin = getAdmin(session);
        if (admin == null) return "redirect:/login";

        List<Course> pendingCourses = facade.getPendingCourses();
        List<Course> allCourses = facade.getAllCourses();

        model.addAttribute("user", admin);
        model.addAttribute("pendingCourses", pendingCourses);
        model.addAttribute("allCourses", allCourses);
        return "admin/dashboard";
    }

    @PostMapping("/approve/{courseId}")
    public String approveCourse(@PathVariable Long courseId,
                                 HttpSession session,
                                 RedirectAttributes redirectAttributes) {
        Admin admin = getAdmin(session);
        if (admin == null) return "redirect:/login";

        String result = facade.approveCourse(courseId);
        redirectAttributes.addFlashAttribute("message", result);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/reject/{courseId}")
    public String rejectCourse(@PathVariable Long courseId,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Admin admin = getAdmin(session);
        if (admin == null) return "redirect:/login";

        String result = facade.rejectCourse(courseId);
        redirectAttributes.addFlashAttribute("message", result);
        return "redirect:/admin/dashboard";
    }

    private Admin getAdmin(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user instanceof Admin) {
            return (Admin) user;
        }
        return null;
    }
}
