package com.training.student;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(
                        AppConfig.class)) {

            StudentService service =
                    context.getBean(StudentService.class);

            System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");

            // ADD STUDENTS

            System.out.println("\n--- ADD STUDENTS ---");

            service.registerStudent(
                    new Student(101, "Rahul",
                            "rahul@gmail.com", "Java", 21));

            service.registerStudent(
                    new Student(102, "Priya",
                            "priya@gmail.com", "Python", 22));

            service.registerStudent(
                    new Student(103, "Amit",
                            "amit@gmail.com", "Spring", 23));

            // DISPLAY STUDENTS

            System.out.println("\n--- ALL STUDENTS ---");

            service.displayStudents();

            // SEARCH EXISTING STUDENT

            System.out.println("\n--- SEARCH STUDENT ID 102 ---");

            Student found = service.searchStudent(102);

            if (found != null) {

                System.out.println(found);

            } else {

                System.out.println("Student not found");
            }

            // SEARCH MISSING STUDENT

            System.out.println("\n--- SEARCH STUDENT ID 999 ---");

            Student missing = service.searchStudent(999);

            if (missing == null) {

                System.out.println("Student not found");
            }

            // UPDATE STUDENT

            System.out.println("\n--- UPDATE STUDENT ---");

            boolean updated = service.updateStudent(
                    new Student(102, "Priya",
                            "priya@gmail.com", "Spring Boot", 22));

            if (updated) {

                System.out.println("Student updated successfully!");

            } else {

                System.out.println("Student not found");
            }

            // DISPLAY AFTER UPDATE

            System.out.println("\n--- AFTER UPDATE ---");

            service.displayStudents();

            // DELETE STUDENT

            System.out.println("\n--- DELETE STUDENT ID 103 ---");

            boolean deleted = service.deleteStudent(103);

            if (deleted) {

                System.out.println("Student deleted successfully!");

            } else {

                System.out.println("Student not found");
            }

            // DISPLAY AFTER DELETE

            System.out.println("\n--- AFTER DELETE ---");

            service.displayStudents();

            // INVALID INPUT TEST

            System.out.println("\n--- INVALID INPUT TEST ---");

            try {

                service.registerStudent(
                        new Student(104, "",
                                "invalid@gmail.com", "Java", 20));

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("\n===== PROGRAM COMPLETED =====");
        }
    }
}