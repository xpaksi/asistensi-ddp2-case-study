package id.ac.ui.cs.asistensi.entity;

import id.ac.ui.cs.asistensi.behavior.IOvertimeEligible;

public class Staff extends Employee implements IOvertimeEligible {
    public Staff(String name, Division division) {
        super(name, division);
        throw new UnsupportedOperationException("TODO: implement Staff");
    }

    @Override
    public Position getPosition() {
        throw new UnsupportedOperationException("TODO: implement getPosition");
    }

    @Override
    public void reportOvertime(int totalMinutes) {
        throw new UnsupportedOperationException("TODO: implement reportOvertime");
    }
}
