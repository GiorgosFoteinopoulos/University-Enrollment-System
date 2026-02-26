package models;

import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private String major;
    private List<Enrollment> enrollments;

    public Student(int userId, String username, String password, String major) {
        super(userId, username, password);
        if (major == null || major.isBlank())
            throw new IllegalArgumentException("Major cannot be empty");
        this.major = major.trim();
        this.enrollments = new ArrayList<>();

    }

    public void addEnrollment(Enrollment enrollment) {
        if (enrollment == null)
            throw new IllegalArgumentException("Enrollment cannot be null.");
        enrollments.add(enrollment);
    }

    public List<Enrollment> getActiveEnrollments() {
        List<Enrollment> active = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.isActive())
                active.add(e);
        }
        return active;
    }

    public List<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments);
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public String getMajor() {
        return major;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Major: %s | Active Enrollments: %d",
                major, getActiveEnrollments().size());
    }

}
