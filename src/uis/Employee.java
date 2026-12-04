package uis;

public class Employee {
    private final String ssn;
    private final String name;
    private final String email;

    public Employee(String ssn, String name, String email) {
        this.ssn = ssn;
        this.name = name;
        this.email = email;
    }

    public String getSsn() { return ssn; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override
    public String toString() { return name + " (" + ssn + ")"; }
}