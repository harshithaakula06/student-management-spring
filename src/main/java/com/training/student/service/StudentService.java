package com.training.student.service;

import java.util.List;

import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;

public class StudentService {

    private final StudentRepository repository;

    // Constructor Injection
    public StudentService(StudentRepository repository) {

        this.repository = repository;
    }

    // Student Validation
    private void validateStudent(Student student) {

        if (student == null) {

            throw new IllegalArgumentException(
                    "Student cannot be null");
        }

        if (student.getId() <= 0) {

            throw new IllegalArgumentException(
                    "Student ID must be positive");
        }

        if (student.getFullName() == null ||
                student.getFullName().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Student name cannot be empty");
        }

        if (student.getEmail() == null ||
                !student.getEmail().matches(
                        "^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            throw new IllegalArgumentException(
                    "Invalid email address");
        }

        if (student.getCourse() == null ||
                student.getCourse().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Course cannot be empty");
        }

        if (student.getAge() < 16 ||
                student.getAge() > 100) {

            throw new IllegalArgumentException(
                    "Age must be between 16 and 100");
        }
    }

    // Register Student
    public void registerStudent(Student student) {

        validateStudent(student);

        if (repository.findById(student.getId()) != null) {

            throw new IllegalArgumentException(
                    "Student ID already exists");
        }

        repository.save(student);

        System.out.println(
                "Student registered successfully!");
    }

    // Display Students
    public void displayStudents() {

        List<Student> students = repository.findAll();

        if (students.isEmpty()) {

            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {

            System.out.println(student);
        }
    }

    // Search Student
    public Student searchStudent(int id) {

        return repository.findById(id);
    }

    // Update Student
    public boolean updateStudent(Student student) {

        validateStudent(student);

        return repository.update(student);
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        return repository.deleteById(id);
    }
}