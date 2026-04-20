package com.ooad.registration.config;

import com.ooad.registration.model.*;
import com.ooad.registration.observer.EventManager;
import com.ooad.registration.observer.NotificationObserver;
import com.ooad.registration.repository.CourseRepository;
import com.ooad.registration.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with sample data on application startup.
 * Also wires up the Observer pattern subscriptions.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final EventManager eventManager;
    private final NotificationObserver notificationObserver;

    public DataInitializer(UserRepository userRepository,
                           CourseRepository courseRepository,
                           EventManager eventManager,
                           NotificationObserver notificationObserver) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.eventManager = eventManager;
        this.notificationObserver = notificationObserver;
    }

    @Override
    public void run(String... args) {
        // Wire up Observer pattern subscriptions
        eventManager.subscribe("ENROLLMENT", notificationObserver);
        eventManager.subscribe("DROP", notificationObserver);
        eventManager.subscribe("COURSE_APPROVED", notificationObserver);

        // Create sample Admin
        Admin admin = new Admin("Admin User", "admin@university.com", "admin123");
        admin.setRoleLevel("SUPER_ADMIN");
        userRepository.save(admin);

        // Create sample Instructors
        Instructor instructor1 = new Instructor("Dr. Smith", "smith@university.com", "inst123");
        instructor1.setSpecialization("Computer Science");
        userRepository.save(instructor1);

        Instructor instructor2 = new Instructor("Dr. Johnson", "johnson@university.com", "inst123");
        instructor2.setSpecialization("Data Science");
        userRepository.save(instructor2);

        // Create sample Students
        Student student1 = new Student("Alice", "alice@university.com", "stu123");
        student1.setDepartment("CSE");
        userRepository.save(student1);

        Student student2 = new Student("Bob", "bob@university.com", "stu123");
        student2.setDepartment("ISE");
        userRepository.save(student2);

        // Create sample Courses
        Course c1 = new Course("Artificial Intelligence", "Introduction to AI concepts and algorithms", 30, instructor1);
        c1.setStatus(CourseStatus.OPEN);
        courseRepository.save(c1);

        Course c2 = new Course("Machine Learning", "Fundamentals of ML including supervised and unsupervised learning", 25, instructor1);
        c2.setStatus(CourseStatus.OPEN);
        courseRepository.save(c2);

        Course c3 = new Course("Data Structures", "Advanced data structures and algorithms", 35, instructor2);
        c3.setStatus(CourseStatus.OPEN);
        courseRepository.save(c3);

        Course c4 = new Course("Deep Learning", "Neural networks and deep learning architectures", 20, instructor2);
        c4.setStatus(CourseStatus.PENDING_APPROVAL);
        courseRepository.save(c4);

        Course c5 = new Course("Cloud Computing", "AWS, Azure, and GCP fundamentals", 40, instructor1);
        c5.setStatus(CourseStatus.PENDING_APPROVAL);
        courseRepository.save(c5);

        System.out.println("=== Sample data initialized ===");
        System.out.println("Admin:       admin@university.com / admin123");
        System.out.println("Instructor:  smith@university.com / inst123");
        System.out.println("Student:     alice@university.com / stu123");
    }
}
