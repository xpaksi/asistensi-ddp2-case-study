package id.ac.ui.cs.asistensi.entity;

import id.ac.ui.cs.asistensi.behavior.IAttendable;

import java.util.ArrayList;
import java.util.List;

public abstract class Employee implements IAttendable {
    private int id;
    private final String name;
    private final Division division;
    
    private final List<Attendance> attendances;
 
    protected Employee(String name, Division division) {
        this.name = name;
        this.division = division;
        
        this.attendances = new ArrayList<>();
    }

    public void assignId(int id) {
        if (this.id != 0 || id <= 0) {
            throw new IllegalStateException("A positive ID can only be assigned once.");
        }
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Division getDivision() {
        return division;
    }

    public abstract Position getPosition();

    public List<Attendance> getAttendances() {
        return List.copyOf(attendances);
    }

    @Override
    public void reportAttendance(AttendanceStatus status, String reason) {
        this.attendances.add(new Attendance(status, reason));
    }
}
