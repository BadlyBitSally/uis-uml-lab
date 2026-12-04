package uis;

import java.util.ArrayList;
import java.util.List;

public class Institute {
    private final String name;
    private final String address;
    private final List<ResearchStaff> researchers = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<ResearchStaff> getResearchers() { return researchers; }

    public void addResearcher(ResearchStaff researcher) {
        if (!researchers.contains(researcher)) {
            researchers.add(researcher);
            researcher.attachToInstitute(this);
        }
    }

    public void removeResearcher(ResearchStaff researcher) {
        researchers.remove(researcher);
    }

    @Override
    public String toString() { return name; }
}