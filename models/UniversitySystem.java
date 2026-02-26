package models;

import java.util.ArrayList;
import java.util.List;

import exceptions.CourseFullException;
import exceptions.EnrollmentNotFoundException;
import exceptions.InvalidLoginException;

public class UniversitySystem {
    private List<Course> courses;
    private List<User> users;
    private List<Enrollment> enrollments;
    private int nextEnrollmentId;

    public UniversitySystem() {
        courses = new ArrayList<>();
        users = new ArrayList<>();
        enrollments = new ArrayList<>();
        nextEnrollmentId = 1;
        loadSampleData();
    }

    private void loadSampleData() {
        Professor prof1 = new Professor(1, "dr.smith", "pass123", "Computer Science");
        Professor prof2 = new Professor(2, "dr.jones", "pass456", "Mathematics");
        users.add(prof1);
        users.add(prof2);

        Student stu1 = new Student(3, "alice", "pass789", "Computer Science");
        Student stu2 = new Student(4, "charlie", "passdef", "Software Engineering");
        Student stu3 = new Student(5, "bob", "passabc", "Mathematics");

        users.add(stu1);
        users.add(stu2);
        users.add(stu3);

        LectureCourse oop = new LectureCourse(1, "Object-Oriented Programming", "Computer Science", 6, 30, 2, true,
                false);

        oop.setSlot(0, new TimeSlot("Monday", "09:00", "11:00", "A101"));
        oop.setSlot(1, new TimeSlot("Wednesday", "09:00", "11:00", "A101"));

        LectureCourse calculus = new LectureCourse(2, "Calculus II", "Mathematics", 5, 25, 1, false, true);
        calculus.setSlot(0, new TimeSlot("Tuesday", "11:00", "13:00", "B202"));

        LabCourse dbLab = new LabCourse(3, "Database Systems Lab", "Computer Science", 4, 20, 1,
                "Laptop with MySQL installed", true);
        dbLab.setSlot(0, new TimeSlot("Thursday", "14:00", "17:00", "Lab-C3"));

        LabCourse statLab = new LabCourse(4, "Statistics Lab", "Mathematics", 3, 15, 1, "Scientific calculator", false);
        statLab.setSlot(0, new TimeSlot("Friday", "10:00", "12:00", "Lab-B1"));

        courses.add(oop);
        courses.add(calculus);
        courses.add(dbLab);
        courses.add(statLab);

        prof1.assignCourse(oop);
        prof1.assignCourse(dbLab);
        prof2.assignCourse(calculus);
        prof2.assignCourse(statLab);

        try {
            enrollStudent(stu1, oop, "2025-09-15");
            enrollStudent(stu1, dbLab, "2025-09-15");
            enrollStudent(stu2, calculus, "2025-09-15");
            enrollStudent(stu3, oop, "2025-09-16");
        } catch (CourseFullException | InvalidLoginException e) {
            System.out.println("Sample data error: " + e.getMessage());
        }
    }

    public User login(String username, String password) throws InvalidLoginException {
        for (User u : users) {
            if (u.login(username, password))
                return u;
        }
        throw new InvalidLoginException("Invalid username or password");
    }

    public List<Course> searchCourses(String department, int minCredits, int maxCredits) {
        List<Course> results = new ArrayList<>();

        for (Course c : courses) {
            boolean matchesDept = (department == null || department.isBlank()
                    || c.getDepartment().equalsIgnoreCase(department));
            boolean matchesMin = (minCredits == 0 || c.getCredits() >= minCredits);
            boolean matchesMax = (maxCredits == 0 || c.getCredits() <= maxCredits);

            if (matchesDept && matchesMin && matchesMax) {
                results.add(c);
            }
        }
        return results;
    }

    public Enrollment enrollStudent(Student student, Course course, String enrollmentDate)
            throws CourseFullException, InvalidLoginException {

        if (student == null || course == null)
            throw new InvalidLoginException("Student and course must not be null");
        course.enroll(student);
        Enrollment enrollment = new Enrollment(nextEnrollmentId++, student, course, enrollmentDate);
        enrollments.add(enrollment);
        student.addEnrollment(enrollment);

        return enrollment;
    }

    public boolean cancelEnrollment(Student student, int enrollmentId) throws EnrollmentNotFoundException {

        for (Enrollment e : student.getEnrollments()) {
            if (e.getEnrollmentId() == enrollmentId) {
                e.cancel();
                return true;
            }
        }
        throw new EnrollmentNotFoundException(
                "Enrollment #" + enrollmentId + " not found for student " + student.getUsername());
    }

    public List<Course> getCourses() {
        return courses;
    }

    public List<User> getUsers() {
        return users;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }
}
