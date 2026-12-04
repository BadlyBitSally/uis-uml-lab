package uis;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Project {

    private final String name;

    private final LocalDate startDate;

    private final LocalDate endDate;

    private final List<ProjectAssignment> participants = new ArrayList<>();

    public Project(String name, LocalDate startDate, LocalDate endDate) {
        // TODO implement here
    }

    public String getName() {
        // TODO implement here
        return "";
    }

    public LocalDate getStartDate() {
        // TODO implement here
        return null;
    }

    public LocalDate getEndDate() {
        // TODO implement here
        return null;
    }

    public List<ProjectAssignment> getParticipants() {
        // TODO implement here
        return null;
    }

    public ProjectAssignment addParticipant(ResearchStaff researcher, int hours) {
        // TODO implement here
        return null;
    }

    public void removeParticipant(ResearchStaff researcher) {
        // TODO implement here
    }

    public String toString() {
        // TODO implement here
        return "";
    }
}
