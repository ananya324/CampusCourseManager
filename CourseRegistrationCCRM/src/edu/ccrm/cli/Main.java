package edu.ccrm.cli;

import edu.ccrm.domain.*;
import edu.ccrm.exceptions.DuplicateEnrollmentException;
import edu.ccrm.exceptions.MaxCreditLimitExceededException;
import edu.ccrm.service.*;

import java.util.Scanner;

public class Main {

    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            printMenu();
            System.out.print("Choose option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addInstructorAndCourse();
                case 3 -> enrollStudent();
                case 4 -> assignGrade();
                case 5 -> listAllStudents();
                case 6 -> listAllCourses();
                case 7 -> listStudentEnrollments();
                case 0 -> exit = true;
                default -> System.out.println("Invalid choice. Try again!");
            }
        }

        System.out.println("Exiting CCRM. Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n--- Campus Course & Records Manager ---");
        System.out.println("1. Add Student");
        System.out.println("2. Add Course (with Instructor)");
        System.out.println("3. Enroll Student in Course");
        System.out.println("4. Assign Grade");
        System.out.println("5. List All Students");
        System.out.println("6. List All Courses");
        System.out.println("7. List Student Enrollments");
        System.out.println("0. Exit");
    }

    private static void addStudent() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Full Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Registration No: ");
        String regNo = scanner.nextLine();

        Student s = new Student(id, name, email, regNo);
        studentService.addStudent(s);
        System.out.println("Student added successfully.");
    }

    private static void addInstructorAndCourse() {
        System.out.print("Instructor ID: ");
        String iid = scanner.nextLine();
        System.out.print("Instructor Name: ");
        String iname = scanner.nextLine();
        System.out.print("Instructor Email: ");
        String iemail = scanner.nextLine();
        System.out.print("Department: ");
        String dept = scanner.nextLine();

        Instructor instructor = new Instructor(iid, iname, iemail, dept);

        System.out.print("Course Code: ");
        String ccode = scanner.nextLine();
        System.out.print("Course Title: ");
        String ctitle = scanner.nextLine();
        System.out.print("Credits: ");
        int credits = Integer.parseInt(scanner.nextLine());
        System.out.print("Semester (SPRING, SUMMER, FALL): ");
        Semester semester = Semester.valueOf(scanner.nextLine().toUpperCase());

        Course course = new Course(ccode, ctitle, credits, instructor, semester, dept);
        courseService.addCourse(course);

        System.out.println("Course and instructor added successfully.");
    }

    private static void enrollStudent() {
        System.out.print("Student ID: ");
        String sid = scanner.nextLine();
        System.out.print("Course Code: ");
        String ccode = scanner.nextLine();

        Student s = studentService.getStudent(sid);
        Course c = courseService.getCourse(ccode);

        if (s == null || c == null) {
            System.out.println("Student or course not found.");
            return;
        }

        try {
            enrollmentService.enroll(s, c);
            System.out.println("Enrollment successful.");
        } catch (DuplicateEnrollmentException | MaxCreditLimitExceededException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void assignGrade() {
        System.out.print("Student ID: ");
        String sid = scanner.nextLine();
        System.out.print("Course Code: ");
        String ccode = scanner.nextLine();
        System.out.print("Grade (S, A, B, C, D, E, F): ");
        Grade grade = Grade.valueOf(scanner.nextLine().toUpperCase());

        Student s = studentService.getStudent(sid);
        Course c = courseService.getCourse(ccode);

        if (s == null || c == null) {
            System.out.println("Student or course not found.");
            return;
        }

        enrollmentService.assignGrade(s, c, grade);
        System.out.println("Grade assigned successfully.");
    }

    private static void listAllStudents() {
        System.out.println("\n--- Students ---");
        studentService.listAll().forEach(System.out::println);
    }

    private static void listAllCourses() {
        System.out.println("\n--- Courses ---");
        courseService.listAll().forEach(System.out::println);
    }

    private static void listStudentEnrollments() {
        System.out.print("Student ID: ");
        String sid = scanner.nextLine();
        Student s = studentService.getStudent(sid);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\n--- Enrollments ---");
        enrollmentService.getEnrollments(s).forEach(System.out::println);
    }
}
