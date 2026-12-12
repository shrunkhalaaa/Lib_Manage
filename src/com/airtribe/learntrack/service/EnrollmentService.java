/*package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.repository.EnrollmentRepo;

import java.util.ArrayList;

public class EnrollmentService {

    private EnrollmentRepo enrollmentRepository;

    // 1. Store all enrollment records
    private ArrayList<Enrollment> enrollments = new ArrayList<>();


    // 2. Automatic Enrollment ID Generator
    private static int nextEnrollmentId = 1;

    public int generateEnrollmentId() {
        return nextEnrollmentId++;
    }


    // 3. Connect StudentService and CourseService
    private StudentService studentService;
    private CourseService courseService;


    // 4. Constructor
    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {

        this.studentService = studentService;
        this.courseService = courseService;
    }


    // 5. Add Enrollment
    public void addEnrollment(Enrollment enrollment) {

        // Find the student
        Student student = studentService.findStudentById(
                enrollment.getStudentId()
        );

        // Find the course
        Course course = courseService.findCourseById(
                enrollment.getCourseId()
        );


        // Check whether student exists
        if (student == null) {

            System.out.println("Student not found!");
            return;
        }


        // Check whether course exists
        if (course == null) {

            System.out.println("Course not found!");
            return;
        }


        // Check whether student is active
        if (!student.isActive()) {

            System.out.println("Student is inactive!");
            return;
        }


        // Check whether course is active
        if (!course.isActive()) {

            System.out.println("Course is inactive!");
            return;
        }


        // Prevent duplicate enrollment
        for (Enrollment existingEnrollment : enrollments) {

            if (existingEnrollment.getStudentId() == enrollment.getStudentId()
                    && existingEnrollment.getCourseId() == enrollment.getCourseId()
                    && !existingEnrollment.getStatus().equals("CANCELLED")) {

                System.out.println("Student is already enrolled in this course!");
                return;
            }
        }


        // Add enrollment to ArrayList
        enrollments.add(enrollment);

        System.out.println("Enrollment added successfully!");
        System.out.println("Generated Enrollment ID: " + enrollment.getId());
    }


    // 6. Display All Enrollments
    public void displayAllEnrollments() {

        if (enrollments.isEmpty()) {

            System.out.println("No enrollments found.");
            return;
        }


        for (Enrollment enrollment : enrollments) {

            System.out.println("----------------------");

            System.out.println("Enrollment ID: " + enrollment.getId());

            System.out.println("Student ID: " + enrollment.getStudentId());

            System.out.println("Course ID: " + enrollment.getCourseId());

            System.out.println("Enrollment Date: " + enrollment.getEnrollmentDate());

            System.out.println("Status: " + enrollment.getStatus());
        }
    }


    // 7. Find Enrollment By ID
    public Enrollment findEnrollmentById(int id) {

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getId() == id) {

                return enrollment;
            }
        }

        return null;
    }


    // 8. Update Enrollment Status
    public void updateEnrollmentStatus(int id, EnrollmentStatus status) {

        Enrollment enrollment = enrollmentRepository.findById(id);


        if (enrollment != null) {

            enrollment.setStatus(status);

            System.out.println("Enrollment status updated successfully!");

        } else {

            System.out.println("Enrollment not found!");
        }
    }

}*/



package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.repository.EnrollmentRepo;

public class EnrollmentService {

    private EnrollmentRepo enrollmentRepository;
    private StudentService studentService;
    private CourseService courseService;

    // Constructor
    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {

        enrollmentRepository = new EnrollmentRepo();
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // Add enrollment
    public void addEnrollment(Enrollment enrollment) {

        Student student = studentService.findStudentById(
                enrollment.getStudentId());

        Course course = courseService.findCourseById(
                enrollment.getCourseId());

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        if (course == null) {
            System.out.println("Course not found!");
            return;
        }

        if (!student.isActive()) {
            System.out.println("Student is inactive!");
            return;
        }

        if (!course.isActive()) {
            System.out.println("Course is inactive!");
            return;
        }

        if (enrollmentRepository.existsByStudentIdAndCourseId(
                enrollment.getStudentId(),
                enrollment.getCourseId())) {

            System.out.println("Student is already enrolled in this course!");
            return;
        }

        enrollmentRepository.save(enrollment);

        System.out.println("Enrollment added successfully!");
        System.out.println("Enrollment ID: " + enrollment.getId());
    }

    // Display all enrollments
    public void displayAllEnrollments() {

        if (enrollmentRepository.findAll().isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        for (Enrollment enrollment : enrollmentRepository.findAll()) {

            System.out.println("----------------------");
            System.out.println("Enrollment ID: " + enrollment.getId());
            System.out.println("Student ID: " + enrollment.getStudentId());
            System.out.println("Course ID: " + enrollment.getCourseId());
            System.out.println("Enrollment Date: " + enrollment.getEnrollmentDate());
            System.out.println("Status: " + enrollment.getStatus());
        }
    }

    // Find enrollment by ID
    public Enrollment findEnrollmentById(int id) {
        return enrollmentRepository.findById(id);
    }

    // Update enrollment status
    public void updateEnrollmentStatus(int id, EnrollmentStatus status) {

        Enrollment enrollment = enrollmentRepository.findById(id);

        if (enrollment != null) {
            enrollment.setStatus(status);
            System.out.println("Enrollment status updated successfully!");
        } else {
            System.out.println("Enrollment not found!");
        }
    }
}

