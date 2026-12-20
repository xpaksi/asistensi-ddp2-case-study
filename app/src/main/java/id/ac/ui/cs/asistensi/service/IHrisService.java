package id.ac.ui.cs.asistensi.service;

import id.ac.ui.cs.asistensi.entity.Attendance;
import id.ac.ui.cs.asistensi.entity.AttendanceStatus;
import id.ac.ui.cs.asistensi.entity.Division;
import id.ac.ui.cs.asistensi.entity.Employee;

import java.io.IOException;
import java.util.List;

public interface IHrisService {
    void updateDatabase() throws IOException;
    Division addDivision(String name);
    Employee addEmployee(String name, int divisionId, int positionId);
    void removeEmployee(int employeeId);
    List<Employee> listEmployees();
    void reportAttendance(int employeeId, AttendanceStatus status, String reason);
    List<Attendance> listAttendance(int employeeId);
    void reportOvertime(int employeeId, int totalMinutes);
}
