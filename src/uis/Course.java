package uis;

public class Course {
    private final int id;
    private final String name;
    private final int weeklyDuration;

    public Course(int id, String name, int weeklyDuration) {
        this.id = id;
        this.name = name;
        this.weeklyDuration = weeklyDuration;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getWeeklyDuration() { return weeklyDuration; }

    @Override
    public String toString() { return id + " " + name + " (" + weeklyDuration + " ч/нед)"; }
}