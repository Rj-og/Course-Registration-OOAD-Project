package com.ooad.registration.service;

import com.ooad.registration.model.*;
import com.ooad.registration.observer.EventManager;
import com.ooad.registration.repository.CourseRepository;
import com.ooad.registration.repository.EnrollmentRepository;
import com.ooad.registration.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of EnrollmentService.
 * Handles enrollment and drop logic with validation.
 *
 * Uses the Observer pattern (EventManager) to notify on enrollment events.
 */
@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final EventManager eventManager;
    private final UserRepository userRepository;

    public EnrollmentServiceImpl(EnrollmentRepository enrollmentRepository,
                                  CourseRepository courseRepository,
                                  EventManager eventManager,
                                  UserRepository userRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.courseRepository = courseRepository;
        this.eventManager = eventManager;
        this.userRepository = userRepository;
    }

    @Override
    @Transactional
    public String enroll(Student student, Course course) {
        // Re-attach student and course to the current persistence context
        Student managedStudent = (Student) userRepository.findById(student.getId()).orElseThrow();
        Course managedCourse = courseRepository.findById(course.getId()).orElseThrow();

        // Check if course is available
        if (managedCourse.getStatus() != CourseStatus.OPEN && managedCourse.getStatus() != CourseStatus.APPROVED) {
            return "Course is not open for enrollment";
        }

        if (!managedCourse.isAvailable()) {
            return "Course is full";
        }

        // Check if already enrolled
        if (enrollmentRepository.existsByStudentAndCourseAndStatus(managedStudent, managedCourse, "CONFIRMED")) {
            return "Already enrolled in this course";
        }

        // Create enrollment record
        Enrollment enrollment = new Enrollment(managedStudent, managedCourse);
        enrollment.confirm();
        enrollmentRepository.save(enrollment);

        // Update course count
        managedCourse.incrementEnrolledCount();
        managedStudent.enrollInCourse(managedCourse);
        courseRepository.save(managedCourse);

        // Observer pattern: notify about enrollment
        eventManager.notify("ENROLLMENT",
            "Successfully enrolled in: " + managedCourse.getTitle(), managedStudent);

        return "Enrollment Successful";
    }

    @Override
    @Transactional
    public String drop(Student student, Course course) {
        // Re-attach student and course to the current persistence context
        Student managedStudent = (Student) userRepository.findById(student.getId()).orElseThrow();
        Course managedCourse = courseRepository.findById(course.getId()).orElseThrow();

        Optional<Enrollment> enrollmentOpt =
            enrollmentRepository.findByStudentAndCourse(managedStudent, managedCourse);

        if (enrollmentOpt.isEmpty()) {
            return "Not enrolled in this course";
        }

        Enrollment enrollment = enrollmentOpt.get();
        enrollment.cancel();
        enrollmentRepository.save(enrollment);

        // Update course count
        managedCourse.decrementEnrolledCount();
        managedStudent.dropCourse(managedCourse);
        courseRepository.save(managedCourse);

        // Observer pattern: notify about drop
        eventManager.notify("DROP",
            "Dropped course: " + managedCourse.getTitle(), managedStudent);

        return "Dropped Successfully";
    }

    @Override
    public List<Enrollment> getStudentEnrollments(Student student) {
        return enrollmentRepository.findByStudentAndStatus(student, "CONFIRMED");
    }

    @Override
    public boolean isEnrolled(Student student, Course course) {
        return enrollmentRepository.existsByStudentAndCourseAndStatus(student, course, "CONFIRMED");
    }
}
