LearnTrack – Student and Course Management System

1. Project Overview

LearnTrack is a console-based Student and Course Management System developed using Core Java.

The application allows an administrator to manage students, courses, and student enrollments through a menu-driven interface.

The project demonstrates object-oriented programming concepts and basic Java collection handling.

2. Features

Student Management
- Add a new student.
- Display all students.
- Search for a student using their ID.
- Deactivate a student.

Course Management
- Add a new course.
- Display all courses.
- Search for a course using its ID.
- Activate or deactivate a course.

Enrollment Management
- Enroll a student in a course.
- Display all enrollments.
- Search for an enrollment using its ID.
- Update enrollment status.
- Prevent duplicate active enrollments.
- Validate student and course availability before enrollment.

3. Technologies Used

- **Language:** Java
- **IDE:** IntelliJ IDEA
- **Collections:** ArrayList
- **Date Handling:** LocalDate
- **Application Type:** Console-based application

4.Core Java Concepts Demonstrated

- Classes and Objects
- Constructors and Constructor Overloading
- Encapsulation
- Inheritance
- Method Overriding
- Polymorphism
- Static Members
- ArrayList
- Exception Handling
- Packages and Modular Programming
- Enums

5. Project Structure

LearnTrack/
│
├── src/
│   └── com/airtribe/learntrack/
│       ├── entity/
│       │   ├── Person.java
│       │   ├── Student.java
│       │   ├── Course.java
│       │   └── Enrollment.java
│       │
│       ├── repository/
│       │   ├── StudentRepository.java
│       │   ├── CourseRepository.java
│       │   └── EnrollmentRepository.java
│       │
│       ├── service/
│       │   ├── StudentService.java
│       │   ├── CourseService.java
│       │   └── EnrollmentService.java
│       │
│       ├── ui/
│       │   └── Main.java
│       │
│       ├── exception/
│       │   ├── EntityNotFoundException.java
│       │   └── InvalidInputException.java
│       │
│       ├── util/
│       │   ├── IdGenerator.java
│       │   └── InputValidator.java
│       │
│       ├── constants/
│       │   ├── AppConstants.java
│       │   └── MenuOptions.java
│       │
│       └── enums/
│           ├── EnrollmentStatus.java
│           └── CourseStatus.java
│
└── README.md

6. Class Diagram

The following diagram represents the main classes and their relationships.

classDiagram

    Person <|-- Student

    StudentService --> StudentRepository
    CourseService --> CourseRepository

    EnrollmentService --> EnrollmentRepository
    EnrollmentService --> StudentService
    EnrollmentService --> CourseService

    StudentRepository --> Student
    CourseRepository --> Course
    EnrollmentRepository --> Enrollment

    Enrollment --> EnrollmentStatus

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName()
    }

    class Student {
        -String batch
        -boolean active
        +getDisplayName()
        +isActive()
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
    }

    class StudentRepository
    class CourseRepository
    class EnrollmentRepository

    class StudentService
    class CourseService
    class EnrollmentService

    class Main

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }


Understanding the Relationships

- **Inheritance:** Student extends Person and inherits its common personal details.
- **Service–Repository relationship:** Each service uses its corresponding repository to store and retrieve records.
- **Enrollment dependencies:** EnrollmentService uses StudentService and CourseService to verify that students and courses exist and are active.
- **Main class:** Main acts as the entry point and connects the console menus to the service classes.
- **Enum relationship:** Enrollment uses EnrollmentStatus to represent its current state.

7. How to Run the Project

1. Clone or download the project.
2. Open the project in IntelliJ IDEA.
3. Make sure a compatible JDK is configured.
4. Navigate to `com.airtribe.learntrack.ui.Main`.
5. Run the `main()` method.
6. Use the console menu to manage students, courses, and enrollments.



8. Data Storage

The application currently stores records in ArrayList collections in memory. Data is not permanently stored and will be lost when the application terminates.

9. Project Objective

The objective of LearnTrack is to apply Core Java and object-oriented programming concepts by building a modular, menu-driven management appliaction.


10. Application Workflow

The application follows a layered architecture:

1. **UI Layer:** Main.java displays menus and accepts user input.
2. **Service Layer:** Handles application logic for students, courses, and enrollments.
3. **Repository Layer:** Stores and retrieves records using ArrayList.
4. **Entity Layer:** Contains the Student, Course, Person, and Enrollment classes.

Enrollment Workflow

- The administrator selects a student and a course.
- The application checks whether the student exists and is active.
- It checks whether the course exists and is active.
- It prevents duplicate active enrollments.
- If all validations pass, the enrollment is saved with an ACTIVE status.