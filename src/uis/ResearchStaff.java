package uis;

import java.util.ArrayList;
import java.util.List;

public class ResearchStaff extends Employee {
    private final String researchArea;
    private final List<Institute> institutes = new ArrayList<>();
    private final List<ProjectAssignment> assignments = new ArrayList<>();

    public ResearchStaff(String ssn, String name, String email, String researchArea) {
        super(ssn, name, email);
        this.researchArea = researchArea;
    }

    public String getResearchArea() { return researchArea; }
    public List<Institute> getInstitutes() { return institutes; }
    public List<ProjectAssignment> getAssignments() { return assignments; }

    public void attachToInstitute(Institute institute) {
        if (!institutes.contains(institute)) {
            institutes.add(institute);
            institute.addResearcher(this);
        }
    }

    public void joinProject(Project project, int hours) {
        assignments.add(project.addParticipant(this, hours));
    }

    public int getTotalProjectHours() {
        int sum = 0;
        for (ProjectAssignment a : assignments) {
            sum += a.getHours();
        }
        return sum;
    }

    public void leave() {
        for (ProjectAssignment a : assignments) {
            a.getProject().removeParticipant(this);
        }
        assignments.clear();
        for (Institute i : institutes) {
            i.removeResearcher(this);
        }
        institutes.clear();
    }
}