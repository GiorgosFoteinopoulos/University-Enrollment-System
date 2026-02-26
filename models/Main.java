package models;

import java.util.List;
import java.util.Scanner;

import exceptions.CourseFullException;
import exceptions.EnrollmentNotFoundException;
import exceptions.InvalidGradeException;
import exceptions.InvalidLoginException;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static UniversitySystem system = new UniversitySystem();
    private static RecommendationEngine recommender = new RecommendationEngine();

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║  University Course Enrollment System ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            User user = promptLogin();
            if (user == null) {
                running = false;
            } else if (user instanceof Student) {
                showStudentMenu((Student) user);
            } else if (user instanceof Professor) {
                showProfessorMenu((Professor) user);
            }
        }
        System.out.println("\nGoodbye!");
        scanner.close();
    }

    private static User promptLogin() {
        System.out.println("\n-----------------------------------");
        System.out.println(" 1. Login");
        System.out.println(" 0. Exit");
        System.out.print(" Choice:");
        String choice = scanner.nextLine().trim();

        if (choice.equals("0"))
            return null;

        System.out.print("Username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        try {
            User user = system.login(username, password);
            System.out.println("\n Welcome, " + user.getUsername() + "! (" + user.getRole() + ")");
            return user;
        } catch (InvalidLoginException e) {
            System.out.println(" Login failed: " + e.getMessage());
            return promptLogin();
        }
    }

    private static void showStudentMenu(Student student) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n======================= STUDENT MENU =================");
            System.out.println(" 1. Browse all courses");
            System.out.println(" 2. Search courses");
            System.out.println(" 3. Enroll in a course");
            System.out.println(" 4. View my enrollments");
            System.out.println(" 5. Cancel an enrollment");
            System.out.println(" 6. Leave feedback on a course");
            System.out.println(" 7. Get course recommendations");
            System.out.println(" 0. Logout");
            System.out.println(" Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    browseAllCourses();
                    break;
                case "2":
                    searchCourses();
                    break;
                case "3":
                    enrollInCourse(student);
                    break;
                case "4":
                    viewEnrollments(student);
                    break;
                case "5":
                    cancelEnrollment(student);
                    break;
                case "6":
                    leaveFeedback(student);
                    break;
                case "7":
                    showRecommendations(student);
                    break;
                case "0":
                    inMenu = false;
                default:
                    System.out.println(" Invalid option. Please try again");
            }
        }
    }

    private static void showProfessorMenu(Professor professor) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n========= PROFESSOR MENU ==============");
            System.out.println(" 1. View assigned courses");
            System.out.println(" 2. Add grade to a course");
            System.out.println(" 3. Generate performance report");
            System.out.println(" 0. Logout");
            System.out.println(" Choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    viewAssignedCourses(professor);
                    break;
                case "2":
                    addGradeToCourse(professor);
                    break;
                case "3":
                    System.out.println(professor.generateReport());
                    break;
                case "0":
                    inMenu = false;
                default:
                    System.out.println(" Invalid option. Please try again.");
            }
        }
    }

    private static void browseAllCourses() {
        List<Course> all = system.getCourses();
        if (all.isEmpty()) {
            System.out.println(" No courses available.");
        } else {
            for (Course c : all)
                System.out.println("  . " + c);
        }
    }

    private static void searchCourses() {
        System.out.print(" Department (leave blank for any): ");
        String dept = scanner.nextLine().trim();

        int minCredits = 0;
        int maxCredits = 0;
        try {
            System.out.println(" Min credits (0 = no minimum): ");
            minCredits = Integer.parseInt(scanner.nextLine().trim());
            System.out.print(" Max credits (0 = no maximum): ");
            maxCredits = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println(" Invalid input - using 0 for credit filters.");
        }

        List<Course> results = system.searchCourses(dept, minCredits, maxCredits);
        System.out.println("\n -- Search Results -----------------------");
        if (results.isEmpty()) {
            System.out.println(" No courses matched your search. ");
        } else {
            for (Course c : results)
                System.out.println("  . " + c);
        }
    }

    private static void enrollInCourse(Student student) {
        browseAllCourses();
        System.out.print("\n Enter Course ID to enroll in: ");
        try {
            int courseId = Integer.parseInt(scanner.nextLine().trim());
            Course target = findCourseById(courseId);

            if (target == null) {
                System.out.println(" Course not found.");
                return;
            }
            Enrollment e = system.enrollStudent(student, target, getTodayDate());
            System.out.println(" Enrolled successfully! " + e);
        } catch (NumberFormatException ex) {
            System.out.println(" Invalid course ID. ");
        } catch (CourseFullException ex) {
            System.out.println(" x " + ex.getMessage());
        } catch (InvalidLoginException ex) {
            System.out.println(" x " + ex.getMessage());
        }
    }

    private static void viewEnrollments(Student student) {
        List<Enrollment> active = student.getActiveEnrollments();
        System.out.println("\n ---- Your Active Enrollments -----------");
        if (active.isEmpty()) {
            System.out.println(" You have no active enrollments.");
        } else {
            for (Enrollment e : active)
                System.out.println(" . " + e);
        }
    }

    private static void cancelEnrollment(Student student) {
        viewEnrollments(student);
        System.out.print("\n Enter Enrollment ID to cancel: ");
        try {
            int id = Integer.parseInt(scanner.nextLine().trim());
            system.cancelEnrollment(student, id);
            System.out.println(" Enrollment #" + id + " cancelled.");
        } catch (NumberFormatException ex) {
            System.out.println(" Invalid enrollment ID. ");
        } catch (EnrollmentNotFoundException ex) {
            System.out.println(" x " + ex.getMessage());
        }
    }

    private static void leaveFeedback(Student student) {
        viewEnrollments(student);
        System.out.print("\n Enter Course ID to leave feedback on: ");
        try {
            int courseId = Integer.parseInt(scanner.nextLine().trim());
            Course target = findCourseById(courseId);

            if (target == null) {
                System.out.println(" Course not found.");
                return;
            }
            System.out.print(" Your feedback comment: ");
            String comment = scanner.nextLine().trim();
            target.addFeedback(comment);

            System.out.print(" Your grade for this course (0-100): ");
            double grade = Double.parseDouble(scanner.nextLine().trim());
            target.addGrade(grade);

            System.out.println(" Feedback and grade recorded. Thank you!");
        } catch (NumberFormatException ex) {
            System.out.println(" Invalid input.");
        } catch (InvalidGradeException ex) {
            System.out.println(" x " + ex.getMessage());
        }
    }

    private static void showRecommendations(Student student) {
        List<Course> recs = recommender.recommend(student, system.getCourses());
        System.out.println("\n --- Recommended Courses For You -------");
        if (recs.isEmpty()) {
            System.out.println(" No recommendations available right now.");
        } else {
            for (Course c : recs)
                System.out.println(" * " + c);
        }
    }

    private static void viewAssignedCourses(Professor professor) {
        List<Course> assigned = professor.getAssignedCourses();
        System.out.println("\n ---- Your Assigned Courses -----------");
        if (assigned.isEmpty()) {
            System.out.println(" No courses assigned.");
        } else {
            for (Course c : assigned)
                System.out.println("  . " + c);
        }
    }

    private static void addGradeToCourse(Professor professor) {
        viewAssignedCourses(professor);
        System.out.print("\n Enter Course ID to add a grade to: ");
        try {
            int courseId = Integer.parseInt(scanner.nextLine().trim());
            Course target = findCourseById(courseId);

            if (target == null || !professor.getAssignedCourses().contains(target)) {
                System.out.println(" Course not found or not assigned to you.");
                return;
            }

            System.out.print(" Enter grade (0-100): ");
            double grade = Double.parseDouble(scanner.nextLine().trim());
            target.addGrade(grade);
            System.out.printf(" Grade %.1f added. New average: %.1f%n", grade, target.getAverageGrade());
        } catch (NumberFormatException ex) {
            System.out.println(" Invalid input.");
        } catch (InvalidGradeException ex) {
            System.out.println(" x " + ex.getMessage());
        }
    }

    private static Course findCourseById(int id) {
        for (Course c : system.getCourses()) {
            if (c.getCourseId() == id)
                return c;
        }
        return null;
    }

    private static String getTodayDate() {
        return java.time.LocalDate.now().toString();
    }
}
