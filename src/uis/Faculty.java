package uis;

import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private final String name;
    private final List<Institute> institutes = new ArrayList<>();
    private Employee dean;

    public Faculty(String name) { this.name = name; }

    public String getName() { return name; }
    public List<Institute> getInstitutes() { return institutes; }
    public Employee getDean() { return dean; }

    public void addInstitute(Institute institute) { institutes.add(institute); }
    public void setDean(Employee dean) { this.dean = dean; }

    @Override
    public String toString() { return name; }
}