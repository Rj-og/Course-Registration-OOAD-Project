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
 * Controller for Instructor operations.
 *
 * Design Principle: SRP — Only handles instructor-related requests.
 */
@Controller
@RequestMapping("/instructor")
public class InstructorController {

    private final RegistrationFacade facade;

    public InstructorController(RegistrationFacade facade) {
        this.facade = facade;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Instructor instructor = getInstructor(session);
        if (instructor == null) return "redirect:/login";

        List<Course> courses = facade.getInstructorCourses(instructor);

        model.addAttribute("user", instructor);
        model.addAttribute("courses", courses);
        return "instructor/dashboard";
    }

    @PostMapping("/create-course")
    public String createCourse(@RequestParam String title,
                                @RequestParam String description,
                                @RequestParam int capacity,
                                HttpSession session,
                                RedirectAttributes redirectAttributes) {
        Instructor instructor = getInstructor(session);
        if (instructor == null) return "redirect:/login";

        facade.createCourse(instructor, title, description, capacity);
        redirectAttributes.addFlashAttribute("message", "Course created and sent for approval!");
        return "redirect:/instructor/dashboard";
    }

    private Instructor getInstructor(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user instanceof Instructor) {
            return (Instructor) user;
        }
        return null;
    }
}
