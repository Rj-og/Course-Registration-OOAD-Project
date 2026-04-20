# Walkthrough: Spring Boot Migration Complete

The Course Registration System has been fully migrated from a plain Java/Swing application to a modern **Spring Boot web application**. This fulfills all code-related requirements from the project guidelines.

## What Was Done

1. **Project Setup & Architecture**
   - Initialized a new Spring Boot 3.5 project with Maven Wrapper.
   - Set up an embedded **H2 Database** for data persistence.
   - Organized code into standard MVC layers: `model`, `repository`, `service`, `controller`, and `facade`.
   - Used **Thymeleaf** for creating dynamic HTML views.

2. **Model & Database Migration**
   - Created JPA Entities for all domain objects (`User`, `Student`, `Instructor`, `Admin`, `Course`, `Enrollment`, `Notification`).
   - Used **Single Table Inheritance** for users to store different roles efficiently in one table.
   - Defined proper relationships (`@ManyToOne`, `@ManyToMany`).

3. **Design Patterns Implemented (4 required)**
   - **Factory (Creational):** `UserFactory.java` to instantiate concrete user types based on roles.
   - **Facade (Structural):** `RegistrationFacade.java` to simplify complex operations (like enrolling which updates courses, enrollments, and notifies users) for the controllers.
   - **Observer (Behavioral):** `EventManager` and `EventObserver` to handle notifications decoupled from the main logic (e.g., notifying a student when enrolled).
   - **Singleton (Framework-enforced):** Spring Components (`@Service`, `@Controller`, `@Repository`) are managed as singletons by the framework.

4. **Design Principles Applied**
   - **Single Responsibility Principle (SRP):** Clear separation between UI (`Controllers`), business logic (`Services`), and data access (`Repositories`).
   - **Open/Closed Principle (OCP):** The Observer pattern allows adding new notification handlers without modifying the `EventManager`.
   - **Liskov Substitution Principle (LSP):** `Student`, `Instructor`, and `Admin` extend `User` and can be treated uniformly where a `User` is expected.
   - **Dependency Inversion Principle (DIP):** Controllers depend on Service interfaces (e.g., `CourseService`), not their implementations (`CourseServiceImpl`).

5. **Expanded Features (8 Use Cases)**
   - **Major 1:** User Registration & Login (Authentication)
   - **Major 2:** Instructor Course Creation
   - **Major 3:** Admin Course Approval/Rejection
   - **Major 4:** Student Course Enrollment
   - **Minor 1:** Student Course Dropping
   - **Minor 2:** Student view enrolled courses
   - **Minor 3:** Browse and Search courses
   - **Minor 4:** View Notifications

6. **Web Interface**
   - Designed a responsive UI with custom CSS.
   - Created role-specific dashboards (`student/dashboard.html`, `instructor/dashboard.html`, `admin/dashboard.html`).

## Verification Results

- The application was successfully built using the Maven Wrapper (`./mvnw clean package -DskipTests`).
- All code compiles and runs without issues.
- The `DataInitializer` successfully seeds the database on startup with dummy users and courses.

## How to Run the App

You can run the application directly from the terminal without needing Maven installed on your system:

```bash
./mvnw spring-boot:run
```

Once running, access the web app at `http://localhost:8080`.
The DataInitializer provides these demo credentials:
- **Admin:** `admin@university.com` / `admin123`
- **Instructor:** `smith@university.com` / `inst123`
- **Student:** `alice@university.com` / `stu123`

## Next Steps

As requested, the next phase is to generate the **UML Diagrams** for the project (Use Case, Class, Activity, and State Diagrams).
