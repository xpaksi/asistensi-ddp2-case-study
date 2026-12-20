package id.ac.ui.cs.asistensi.entity;

import id.ac.ui.cs.asistensi.behavior.IAttendable;

import java.util.List;

public abstract class Employee implements IAttendable {
    
 
    protected Employee(String name, Division division) {
        throw new UnsupportedOperationException("TODO: implement Employee");
    }

    public void assignId(int id) {
        throw new UnsupportedOperationException("TODO: implement assignId");
    }

    public int getId() {
        throw new UnsupportedOperationException("TODO: implement getId");
    }

    public String getName() {
        throw new UnsupportedOperationException("TODO: implement getName");
    }

    public Division getDivision() {
        throw new UnsupportedOperationException("TODO: implement getDivision");
    }

    public abstract Position getPosition();

    public List<Attendance> getAttendances() {
        throw new UnsupportedOperationException("TODO: implement getAttendances");
    }

    @Override
    public void reportAttendance(AttendanceStatus status, String reason) {
        throw new UnsupportedOperationException("TODO: implement reportAttendance");
    }
}
