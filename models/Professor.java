package models;

import interfaces.Reportable;

import java.util.ArrayList;
import java.util.List;

public class Professor extends User implements Reportable {

    private String department;
    private List<Course> assignedCourses;

    public Professor(int userId, String username, String password, String department) {
        super(userId, username, password);
        if (department == null || department.isBlank())
            throw new IllegalArgumentException("Department cannot be empty.");
        this.department = department.trim();
        this.assignedCourses = new ArrayList<>();
    }

    public void assignCourse(Course course) {
        if (course == null)
            throw new IllegalArgumentException("Course cannot be null");
        if (!assignedCourses.contains(course))
            assignedCourses.add(course);
    }

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("====================================\n");
        sb.append("    PROFESSOR REPORT: ").append(getUsername()).append("\n");
        sb.append(" Department: ").append(department).append("\n");
        sb.append("===========================================\n");

        if (assignedCourses.isEmpty()) {
            sb.append("No courses currently assigned.\n");
        } else {
            for (Course c : assignedCourses) {
                sb.append("\n Course: ").append(c.getTitle())
                        .append(" (").append(c.getCourseType()).append(")\n");

                sb.append("---------------------------------------\n");
                sb.append(" Credits            : ").append(c.getCredits()).append("\n");
                sb.append("  Enrolled          :  ").append(c.getEnrolledStudents().size())
                        .append(" / ").append(c.getCapacity()).append("\n");
                sb.append(String.format(" Occupancy     :  %.1f%%\n", c.getOccupancyRate()));
                sb.append(String.format(" Avg Grade     : %.1f\n", c.getAverageGrade()));
                sb.append(" Feedback    : ").append(c.getFeedback().size()).append(" comment(s)\n");

                sb.append(" Time Slots   :\n");
                for (TimeSlot slot : c.getSlots()) {
                    if (slot != null)
                        sb.append("      -> ").append(slot).append("\n");
                }
            }
        }
        sb.append("====================================\n");
        return sb.toString();
    }

    @Override
    public String getRole() {
        return "Professor";
    }

    public String getDepartment() {
        return department;
    }

    public List<Course> getAssignedCourses() {
        return assignedCourses;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(
                " | Dept: %s | Courses Assigned: %d",
                department, assignedCourses.size());
    }
}
