package uis;

import java.util.ArrayList;
import java.util.List;

public class ResearchStaff extends Employee {

    private final String researchArea;

    private final List<Institute> institutes = new ArrayList<>();

    private final List<ProjectAssignment> assignments = new ArrayList<>();

    public ResearchStaff(String ssn, String name, String email, String researchArea) {
        // TODO implement here
    }

    public String getResearchArea() {
        // TODO implement here
        return "";
    }

    public List<Institute> getInstitutes() {
        // TODO implement here
        return null;
    }

    public List<ProjectAssignment> getAssignments() {
        // TODO implement here
        return null;
    }

    public void attachToInstitute(Institute institute) {
        // TODO implement here
    }

    public void joinProject(Project project, int hours) {
        // TODO implement here
    }

    public int getTotalProjectHours() {
        // TODO implement here
        return 0;
    }

    public void leave() {
        // TODO implement here
    }
}
