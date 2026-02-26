package models;

import java.time.LocalDate;

import exceptions.EnrollmentNotFoundException;

public class Enrollment {
    private int enrollmentId;
    private Student student;
    private Course course;
    private String enrollmentDate;
    private boolean isActive;

    public Enrollment(int enrollmentId, Student student, Course course, String enrollmentDate) {
        if (student == null)
            throw new IllegalArgumentException("Student cannot be null");
        if (course == null)
            throw new IllegalArgumentException("Course cannot be null.");
        if (enrollmentDate == null || enrollmentDate.isBlank())
            throw new IllegalArgumentException("Enrollment date cannot be empty");

        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate.trim();
        this.isActive = true;
    }

    public void cancel() throws EnrollmentNotFoundException {
        if (!isActive)
            throw new EnrollmentNotFoundException("Enrollment #" + enrollmentId + " is already cancelled.");
        isActive = false;
        course.unenroll(student);
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public String getEnrollmentDate() {
        return enrollmentDate;
    }

    public boolean isActive() {
        return isActive;
    }

    @Override
    public String toString() {
        return String.format(
                "Enrollment #%d | Student: %s | Course: %s | Date: %s | Status: %s",
                enrollmentId,
                student.getUsername(),
                course.getTitle(),
                enrollmentDate,
                isActive ? "Active" : "Cancelled");
    }

}
