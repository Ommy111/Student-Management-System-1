package com.studentmanagementsystem.controller;

import java.util.List;
import java.util.Scanner;

import com.studentmanagementsystem.dao.StudentDAO;
import com.studentmanagementsystem.model.Student;

public class StudentController {

    private StudentDAO dao = new StudentDAO();
    private Scanner sc = new Scanner(System.in);

    public void start() {

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    deleteStudent();
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void addStudent() {

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        Student student = new Student(name, email, course);
        dao.addStudent(student);
    }

    private void viewStudents() {

        List<Student> students = dao.getAllStudents();

        System.out.println("\nID | NAME | EMAIL | COURSE");
        System.out.println("--------------------------------");

        for (Student s : students) {
            System.out.println(
                s.getId() + " | " +
                s.getName() + " | " +
                s.getEmail() + " | " +
                s.getCourse()
            );
        }
    }

    private void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();

        dao.deleteStudent(id);
    }
}
