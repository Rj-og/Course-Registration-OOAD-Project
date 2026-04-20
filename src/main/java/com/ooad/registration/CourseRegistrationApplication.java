package com.ooad.registration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Course Registration System.
 * Uses Spring Boot auto-configuration for MVC, JPA, and Thymeleaf.
 */
@SpringBootApplication
public class CourseRegistrationApplication {

    public static void main(String[] args) {
        SpringApplication.run(CourseRegistrationApplication.class, args);
    }
}
