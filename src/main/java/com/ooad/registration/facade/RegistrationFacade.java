package com.ooad.registration.facade;

import com.ooad.registration.model.*;
import com.ooad.registration.service.CourseService;
import com.ooad.registration.service.EnrollmentService;
import com.ooad.registration.repository.NotificationRepository;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * RegistrationFacade — Facade (Structural) design pattern.
 *
 * Design Pattern: FACADE
 * Provides a simplified, unified interface to the complex subsystems involved
 * in course registration. Instead of the controller needing to coordinate
 * CourseService, EnrollmentService, and NotificationRepository separately,
 * it can use this single facade.
 *
 * This simplifies the controller code and decouples it from the internal
 * complexity of the registration workflow.
 */
@Component
public class RegistrationFacade {

    private final CourseService courseService;
    private final EnrollmentService enrollmentService;
    private final NotificationRepository notificationRepository;

    public RegistrationFacade(CourseService courseService,
                               EnrollmentService enrollmentService,
                               NotificationRepository notificationRepository) {
        this.courseService = courseService;
        this.enrollmentService = enrollmentService;
        this.notificationRepository = notificationRepository;
    }

    // --- Student Operations (simplified interface) ---

    /**
     * Enroll a student in a course.
     * Internally coordinates: validation → enrollment → notification.
     */
    public String enrollStudentInCourse(Student student, Long courseId) {
        var courseOpt = courseService.findById(courseId);
        if (courseOpt.isEmpty()) {
            return "Course not found";
        }
        return enrollmentService.enroll(student, courseOpt.get());
    }

    /**
     * Drop a student from a course.
     */
    public String dropStudentFromCourse(Student student, Long courseId) {
        var courseOpt = courseService.findById(courseId);
        if (courseOpt.isEmpty()) {
            return "Course not found";
        }
        return enrollmentService.drop(student, courseOpt.get());
    }

    /**
     * Get all available courses for a student to browse.
     */
    public List<Course> getAvailableCourses() {
        return courseService.findAvailableCourses();
    }

    /**
     * Search courses by keyword.
     */
    public List<Course> searchCourses(String keyword) {
        return courseService.searchCourses(keyword);
    }

    /**
     * Get a student's active enrollments.
     */
    public List<Enrollment> getStudentEnrollments(Student student) {
        return enrollmentService.getStudentEnrollments(student);
    }

    /**
     * Get notifications for a user.
     */
    public List<Notification> getNotifications(User user) {
        return notificationRepository.findByUserOrderByTimestampDesc(user);
    }

    /**
     * Get unread notification count for a user.
     */
    public long getUnreadNotificationCount(User user) {
        return notificationRepository.countByUserAndIsReadFalse(user);
    }

    /**
     * Mark a notification as read.
     */
    public void markNotificationRead(Long notificationId) {
        notificationRepository.findById(notificationId).ifPresent(n -> {
            n.setRead(true);
            notificationRepository.save(n);
        });
    }

    // --- Instructor Operations ---

    /**
     * Create a new course for an instructor.
     */
    public Course createCourse(Instructor instructor, String title, String description, int capacity) {
        return courseService.createCourse(instructor, title, description, capacity);
    }

    /**
     * Get all courses created by an instructor.
     */
    public List<Course> getInstructorCourses(Instructor instructor) {
        return courseService.findByInstructor(instructor);
    }

    // --- Admin Operations ---

    /**
     * Approve a pending course.
     */
    public String approveCourse(Long courseId) {
        return courseService.approveCourse(courseId);
    }

    /**
     * Reject a pending course.
     */
    public String rejectCourse(Long courseId) {
        return courseService.rejectCourse(courseId);
    }

    /**
     * Get all courses pending approval.
     */
    public List<Course> getPendingCourses() {
        return courseService.findByStatus(CourseStatus.PENDING_APPROVAL);
    }

    /**
     * Get all courses in the system.
     */
    public List<Course> getAllCourses() {
        return courseService.findAll();
    }
}
