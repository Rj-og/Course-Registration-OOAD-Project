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
 * Controller for Student operations.
 *
 * Uses the Facade pattern (RegistrationFacade) to simplify interactions
 * with the underlying service layer.
 *
 * Design Principle: SRP — Only handles student-related requests.
 */
@Controller
@RequestMapping("/student")
public class StudentController {

    private final RegistrationFacade facade;

    public StudentController(RegistrationFacade facade) {
        this.facade = facade;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Student student = getStudent(session);
        if (student == null) return "redirect:/login";

        List<Enrollment> enrollments = facade.getStudentEnrollments(student);
        List<Notification> notifications = facade.getNotifications(student);
        long unreadCount = facade.getUnreadNotificationCount(student);

        model.addAttribute("user", student);
        model.addAttribute("enrollments", enrollments);
        model.addAttribute("notifications", notifications);
        model.addAttribute("unreadCount", unreadCount);
        return "student/dashboard";
    }

    @GetMapping("/courses")
    public String browseCourses(@RequestParam(required = false) String search,
                                 HttpSession session, Model model) {
        Student student = getStudent(session);
        if (student == null) return "redirect:/login";

        List<Course> courses;
        if (search != null && !search.trim().isEmpty()) {
            courses = facade.searchCourses(search);
            model.addAttribute("search", search);
        } else {
            courses = facade.getAvailableCourses();
        }

        model.addAttribute("user", student);
        model.addAttribute("courses", courses);
        return "student/courses";
    }

    @PostMapping("/enroll/{courseId}")
    public String enroll(@PathVariable Long courseId,
                          HttpSession session,
                          RedirectAttributes redirectAttributes) {
        Student student = getStudent(session);
        if (student == null) return "redirect:/login";

        String result = facade.enrollStudentInCourse(student, courseId);
        redirectAttributes.addFlashAttribute("message", result);
        return "redirect:/student/courses";
    }

    @PostMapping("/drop/{courseId}")
    public String drop(@PathVariable Long courseId,
                        HttpSession session,
                        RedirectAttributes redirectAttributes) {
        Student student = getStudent(session);
        if (student == null) return "redirect:/login";

        String result = facade.dropStudentFromCourse(student, courseId);
        redirectAttributes.addFlashAttribute("message", result);
        return "redirect:/student/dashboard";
    }

    @PostMapping("/notifications/{notificationId}/read")
    public String markRead(@PathVariable Long notificationId,
                            HttpSession session) {
        Student student = getStudent(session);
        if (student == null) return "redirect:/login";

        facade.markNotificationRead(notificationId);
        return "redirect:/student/dashboard";
    }

    private Student getStudent(HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user instanceof Student) {
            return (Student) user;
        }
        return null;
    }
}
