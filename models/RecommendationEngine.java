package models;

import java.util.ArrayList;
import java.util.List;

public class RecommendationEngine {

    public List<Course> recommend(Student student, List<Course> allCourses) {
        List<Course> recommendations = new ArrayList<>();

        List<String> preferredDepts = getPreferredDepartments(student);
        int preferredCredits = getPreferredCredits(student);
        List<Course> alreadyEnrolled = getEnrolledCourses(student);

        if (preferredDepts.isEmpty()) {
            return fallbackTopRated(allCourses, alreadyEnrolled);
        }
        for (Course c : allCourses) {
            if (alreadyEnrolled.contains(c))
                continue;
            if (c.isFull())
                continue;

            boolean matchesDept = preferredDepts.contains(c.getDepartment());
            boolean matchesCredits = (c.getCredits() == preferredCredits);

            if (matchesDept || matchesCredits) {
                recommendations.add(c);
            }
        }

        return recommendations;
    }

    private List<String> getPreferredDepartments(Student student) {
        List<String> departments = new ArrayList<>();
        for (Enrollment e : student.getEnrollments()) {
            String dept = e.getCourse().getDepartment();
            if (!departments.contains(dept)) {
                departments.add(dept);
            }
        }
        return departments;
    }

    private int getPreferredCredits(Student student) {
        List<Enrollment> enrollments = student.getEnrollments();
        if (enrollments.isEmpty())
            return 0;

        int bestCredits = 0;
        int bestCount = 0;

        for (Enrollment e : enrollments) {
            int credits = e.getCourse().getCredits();
            int count = 0;
            for (Enrollment e2 : enrollments) {
                if (e2.getCourse().getCredits() == credits)
                    count++;
            }
            if (count > bestCount) {
                bestCount = count;
                bestCredits = credits;
            }
        }
        return bestCredits;
    }

    private List<Course> getEnrolledCourses(Student student) {
        List<Course> courses = new ArrayList<>();
        for (Enrollment e : student.getActiveEnrollments()) {
            courses.add(e.getCourse());
        }
        return courses;
    }

    private List<Course> fallbackTopRated(List<Course> allCourses, List<Course> alreadyEnrolled) {
        List<Course> available = new ArrayList<>();
        for (Course c : allCourses) {
            if (!alreadyEnrolled.contains(c) && !c.isFull()) {
                available.add(c);
            }
        }
        for (int i = 0; i < available.size() - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < available.size(); j++) {
                if (available.get(j).getAverageGrade() > available.get(maxIdx).getAverageGrade()) {
                    maxIdx = j;
                }
            }
            Course temp = available.get(i);
            available.set(i, available.get(maxIdx));
            available.set(maxIdx, temp);
        }
        return available;
    }

}
