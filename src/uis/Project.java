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
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("Дата окончания раньше даты начала");
        }
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getName() { return name; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public List<ProjectAssignment> getParticipants() { return participants; }

    public ProjectAssignment addParticipant(ResearchStaff researcher, int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Число часов должно быть положительным");
        }
        ProjectAssignment assignment = new ProjectAssignment(researcher, this, hours);
        participants.add(assignment);
        return assignment;
    }

    public void removeParticipant(ResearchStaff researcher) {
        participants.removeIf(a -> a.getResearcher() == researcher);
    }

    @Override
    public String toString() { return name + " (" + startDate + " – " + endDate + ")"; }
}