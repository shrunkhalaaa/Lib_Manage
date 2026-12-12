package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;

    public class CourseRepo{
        // Store courses
        private ArrayList<Course> courses = new ArrayList<>();


        // Save course
        public void save(Course course) {
            courses.add(course);
        }


        // Get all courses
        public ArrayList<Course> findAll() {
            return courses;
        }


        // Find course by ID
        public Course findById(int id) {

            for (Course course : courses) {

                if (course.getId() == id) {
                    return course;
                }
            }

            return null;
        }


        // Check whether course exists
        public boolean existsById(int id) {
            return findById(id) != null;
        }


        // Delete course
        public void delete(Course course) {
            courses.remove(course);
        }
    }

