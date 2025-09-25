import java.util.ArrayList;
import java.util.Scanner;

public class RegistrationSystem {
    private ArrayList<Course> availableCourses;
    private Student student;

    public RegistrationSystem() {
        availableCourses = new ArrayList<>();
        // Add some sample courses
        availableCourses.add(new Course("CSE101", "Introduction to Programming", 4));
        availableCourses.add(new Course("MAT201", "Discrete Mathematics", 3));
        availableCourses.add(new Course("CSE202", "Data Structures", 4));
        availableCourses.add(new Course("CSE303", "Operating Systems", 3));
        availableCourses.add(new Course("CSE404", "Database Systems", 3));
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        student = new Student(name);

        int choice;
        do {
            System.out.println("\n--- Course Registration System ---");
            System.out.println("1. View Available Courses");
            System.out.println("2. Register for a Course");
            System.out.println("3. Drop a Course");
            System.out.println("4. View Registered Courses & Total Credits");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    viewAvailableCourses();
                    break;
                case 2:
                    registerCourse(sc);
                    break;
                case 3:
                    dropCourse(sc);
                    break;
                case 4:
                    viewRegisteredCourses();
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }

    private void viewAvailableCourses() {
        System.out.println("\nAvailable Courses:");
        for (Course c : availableCourses) {
            System.out.println(c);
        }
    }

    private void registerCourse(Scanner sc) {
        System.out.print("Enter course code to register: ");
        String code = sc.nextLine();
        for (Course c : availableCourses) {
            if (c.getCode().equalsIgnoreCase(code)) {
                if (student.addCourse(c)) {
                    System.out.println("Course added successfully!");
                } else {
                    System.out.println("Cannot add course. Credit limit exceeded (Max 21).");
                }
                return;
            }
        }
        System.out.println("Course not found!");
    }

    private void dropCourse(Scanner sc) {
        System.out.print("Enter course code to drop: ");
        String code = sc.nextLine();
        if (student.dropCourse(code)) {
            System.out.println("Course dropped successfully!");
        } else {
            System.out.println("Course not found in your registered list.");
        }
    }

    private void viewRegisteredCourses() {
        System.out.println("\nRegistered Courses:");
        for (Course c : student.getRegisteredCourses()) {
            System.out.println(c);
        }
        System.out.println("Total Credits: " + student.getTotalCredits());
        if (student.getTotalCredits() < 15) {
            System.out.println("⚠ Warning: Minimum 15 credits required!");
        }
    }

    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();
        system.start();
    }
}
