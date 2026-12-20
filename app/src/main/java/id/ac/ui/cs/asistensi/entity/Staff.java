package id.ac.ui.cs.asistensi.entity;

import id.ac.ui.cs.asistensi.behavior.IOvertimeEligible;

import java.util.ArrayList;
import java.util.List;

public class Staff extends Employee implements IOvertimeEligible {
    private List<Integer> overtimes;
    public Staff(String name, Division division) {
        super(name, division);
        this.overtimes = new ArrayList<>();
    }

    @Override
    public Position getPosition() {
        return Position.STAFF;
    }

    @Override
    public void reportOvertime(int totalMinutes) {    
        this.overtimes.add(totalMinutes);
    }
}
