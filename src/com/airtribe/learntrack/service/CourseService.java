/*package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.repository.CourseRepo;

import java.util.ArrayList;

public class CourseService {

    private CourseRepo courseRepository;

    public CourseService() {
        courseRepository = new CourseRepo();
    }
    private ArrayList<Course> courses = new ArrayList<>();

    public void addCourse(Course course) {
        courses.add(course);
        System.out.println("Courses added succesfully!");
    }

    public void displayAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses found!");
            return;
        }
        for (Course course : courses) {
            System.out.println("----------------------");
            System.out.println("ID: " + course.getId());
            System.out.println("Course Name: " + course.getCourseName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Duration: " + course.getDurationInWeeks() + " weeks");
            System.out.println("Active: " + course.isActive());
        }
    }

    public Course findCourseById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    public void deactivateCourse(int id) {
        Course course = findCourseById(id);

        if (course != null) {
            course.setActive(false);

            System.out.println("Courses deactivated succesfully");
        } else {
            System.out.println("Courses not found!");
        }
    }

    public void activateCourse(int id) {
        Course course = findCourseById(id);

        if (course != null) {
            course.setActive(true);

            System.out.println("Courses activated succesfully");
        } else {
            System.out.println("Courses not found!");
        }
    }
}*/


package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.repository.CourseRepo;

public class CourseService {

    private CourseRepo courseRepository;

    // Constructor
    public CourseService() {
        courseRepository = new CourseRepo();
    }

    // Add a course
    public void addCourse(Course course) {
        courseRepository.save(course);
        System.out.println("Course added successfully!");
    }

    // Display all courses
    public void displayAllCourses() {

        if (courseRepository.findAll().isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (Course course : courseRepository.findAll()) {

            System.out.println("----------------------");
            System.out.println("ID: " + course.getId());
            System.out.println("Course Name: " + course.getCourseName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Duration: " + course.getDurationInWeeks() + " weeks");
            System.out.println("Active: " + course.isActive());
        }
    }

    // Find course by ID
    public Course findCourseById(int id) {
        return courseRepository.findById(id);
    }

    // Deactivate a course
    public void deactivateCourse(int id) {

        Course course = courseRepository.findById(id);

        if (course != null) {
            course.setActive(false);
            System.out.println("Course deactivated successfully!");
        } else {
            System.out.println("Course not found!");
        }
    }

    // Activate a course
    public void activateCourse(int id) {

        Course course = courseRepository.findById(id);

        if (course != null) {
            course.setActive(true);
            System.out.println("Course activated successfully!");
        } else {
            System.out.println("Course not found!");
        }
    }
}
