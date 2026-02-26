package models;

import java.util.ArrayList;
import java.util.List;

import exceptions.CourseFullException;
import exceptions.InvalidGradeException;
import interfaces.Gradable;

public abstract class Course implements Gradable {

    private int courseId;
    private String title;
    private String department;
    private int credits;
    private int capacity;
    private TimeSlot[] slots;
    private List<Student> enrolledStudents;
    private List<Double> grades;
    private List<String> feedback;

    public Course(int courseId, String title, String department, int credits, int capacity, int numSlots) {
        if (courseId < 0)
            throw new IllegalStateException("Course ID cannot be negative");
        if (title == null || title.isBlank())
            throw new IllegalArgumentException("Course Title cannot be empty.");
        if (department == null || department.isBlank())
            throw new IllegalArgumentException("Department cannot be empty.");
        if (credits <= 0)
            throw new IllegalArgumentException("Credit cannot be negative.");
        if (capacity <= 0)
            throw new IllegalArgumentException("Capacity cannot be negative.");
        if (numSlots <= 0)
            throw new IllegalArgumentException("Number of slots cannot be negative.");

        this.courseId = courseId;
        this.title = title.trim();
        this.department = department.trim();
        this.credits = credits;
        this.capacity = capacity;
        this.slots = new TimeSlot[numSlots];

        this.enrolledStudents = new ArrayList<>();
        this.grades = new ArrayList<>();
        this.feedback = new ArrayList<>();
    }

    public int getCourseId() {
        return courseId;
    }

    public String getDepartment() {
        return department;
    }

    public int getCredits() {
        return credits;
    }

    public int getCapacity() {
        return capacity;
    }

    public TimeSlot[] getSlots() {
        return slots;
    }

    public String getTitle() {
        return title;
    }

    public boolean enroll(Student student) throws CourseFullException {
        if (student == null)
            throw new IllegalArgumentException("Student cannot be null.");
        if (isFull())
            throw new CourseFullException(
                    "Course \"" + title + "\" is full. Cannot enroll " + student.getUsername() + ".");
        if (enrolledStudents.contains(student))
            return false;

        enrolledStudents.add(student);
        return true;
    }

    public boolean unenroll(Student student) {
        return enrolledStudents.remove(student);
    }

    public boolean isFull() {
        return enrolledStudents.size() >= capacity;
    }

    public double getOccupancyRate() {
        return ((double) enrolledStudents.size() / capacity) * 100.0;
    }

    public void addGrade(double grade) throws InvalidGradeException {
        if (grade < 0.0 || grade > 100.0)
            throw new InvalidGradeException("Grade must be between 0 and 100. Received: " + grade);
        grades.add(grade);
    }

    public double getAverageGrade() {
        if (grades.isEmpty())
            return 0.0;
        Double sum = 0.0;
        for (Double g : grades) {
            sum += g;
        }
        return sum / grades.size();

    }

    public void addFeedback(String comment) {
        if (comment == null || comment.isBlank())
            throw new IllegalArgumentException(" Feedback comment cannot be empty");
        feedback.add(comment);
    }

    public List<String> getFeedback() {
        return new ArrayList<>(feedback);
    }

    public List<Student> getEnrolledStudents() {
        return new ArrayList<>(enrolledStudents);
    }

    public abstract String getCourseType();

    public void setSlot(int index, TimeSlot slot) {
        if (index < 0 || index >= slots.length)
            throw new IndexOutOfBoundsException("Slot index out of range: " + index);
        slots[index] = slot;
    }

    @Override
    public String toString() {
        return String.format(
                "[%s Course #%d] %s | Dept: %s | Credits: %d | Capacity: %d/%d | Avg Grade: %.1f",
                getCourseType(), courseId, title, department,
                credits, enrolledStudents.size(), capacity, getAverageGrade());
    }

}
