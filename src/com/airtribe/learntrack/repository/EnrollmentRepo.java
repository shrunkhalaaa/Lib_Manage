package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import java.util.ArrayList;

public class EnrollmentRepo{
    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    // Save an enrollment
    public void save(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    // Get all enrollments
    public ArrayList<Enrollment> findAll() {
        return enrollments;
    }

    // Find enrollment using ID
    public Enrollment findById(int id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }
        return null;
    }

    // Check whether enrollment ID exists
    public boolean existsById(int id) {
        return findById(id) != null;
    }

    // Delete an enrollment
    public void delete(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }

    // Check whether a student is already enrolled in a course
    public boolean existsByStudentIdAndCourseId(int studentId, int courseId) {

        for (Enrollment enrollment : enrollments) {

            if (enrollment.getStudentId() == studentId
                    && enrollment.getCourseId() == courseId
                    && enrollment.getStatus() != EnrollmentStatus.CANCELLED){

                return true;
            }
        }

        return false;
    }
}
