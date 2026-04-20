package com.ooad.registration.service;

import com.ooad.registration.model.Course;
import com.ooad.registration.model.Enrollment;
import com.ooad.registration.model.Student;

import java.util.List;

/**
 * Service interface for Enrollment operations.
 *
 * Design Principle: DIP — Controllers depend on this abstraction.
 */
public interface EnrollmentService {

    String enroll(Student student, Course course);

    String drop(Student student, Course course);

    List<Enrollment> getStudentEnrollments(Student student);

    boolean isEnrolled(Student student, Course course);
}
