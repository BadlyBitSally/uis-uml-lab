package uis;

import java.util.ArrayList;
import java.util.List;

public class University {
    private final String name;
    private final List<Faculty> faculties = new ArrayList<>();
    private final List<Employee> employees = new ArrayList<>();

    public University(String name) { this.name = name; }

    public String getName() { return name; }
    public List<Faculty> getFaculties() { return faculties; }
    public List<Employee> getEmployees() { return employees; }

    public void addFaculty(Faculty faculty) { faculties.add(faculty); }
    public void addEmployee(Employee employee) { employees.add(employee); }

    public int getNumberOfEmployees() { return employees.size(); }

    public void removeEmployee(Employee employee) {
        employees.remove(employee);
        for (Faculty f : faculties) {
            if (f.getDean() == employee) {
                f.setDean(null);
            }
        }
        if (employee instanceof ResearchStaff) {
            ((ResearchStaff) employee).leave();
        }
    }
}

