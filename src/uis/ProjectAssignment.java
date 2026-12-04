package uis;

public class ProjectAssignment {
    private final ResearchStaff researcher;
    private final Project project;
    private final int hours;

    public ProjectAssignment(ResearchStaff researcher, Project project, int hours) {
        this.researcher = researcher;
        this.project = project;
        this.hours = hours;
    }

    public ResearchStaff getResearcher() { return researcher; }
    public Project getProject() { return project; }
    public int getHours() { return hours; }
}