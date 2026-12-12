package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.repository.StudentRepository;

public class StudentService {
    private StudentRepository studentRepository;

    public StudentService() {
        studentRepository = new StudentRepository();
    }

    public void addStudent(Student student) {
        studentRepository.save(student);
        System.out.println("Student added succesfully");
    }

    public void displayAllStudents() {
        if (studentRepository.findAll().isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : studentRepository.findAll()) {
            System.out.println("----------------------");
            System.out.println("ID: " + student.getId());
            System.out.println("Name: " + student.getDisplayName());
            System.out.println("Email: " + student.getEmail());
            System.out.println("Batch: " + student.getBatch());
            System.out.println("Active: " + student.isActive());
        }
    }

    public Student findStudentById(int id) {
        return studentRepository.findById(id);
    }

    public void deactivateStudent(int id) {
        Student student = studentRepository.findById(id);

        if (student != null) {
            student.setActive(false);
            System.out.println("Student deactivated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}









