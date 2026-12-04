package uis;

import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchStaff {
    private final List<Course> courses = new ArrayList<>();

    public Lecturer(String ssn, String name, String email, String researchArea) {
        super(ssn, name, email, researchArea);
    }

    public List<Course> getCourses() { return courses; }

    public void assignCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public int getWeeklyHours() {
        int sum = 0;
        for (Course c : courses) {
            sum += c.getWeeklyDuration();
        }
        return sum;
    }
}