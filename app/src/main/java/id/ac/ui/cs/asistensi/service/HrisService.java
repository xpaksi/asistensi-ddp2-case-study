package id.ac.ui.cs.asistensi.service;

import id.ac.ui.cs.asistensi.entity.Attendance;
import id.ac.ui.cs.asistensi.entity.AttendanceStatus;
import id.ac.ui.cs.asistensi.entity.Division;
import id.ac.ui.cs.asistensi.entity.Employee;
import id.ac.ui.cs.asistensi.repository.IDivisionRepository;
import id.ac.ui.cs.asistensi.repository.IEmployeeRepository;

import java.util.List;

public class HrisService implements IHrisService {

    public HrisService(IEmployeeRepository employees, IDivisionRepository divisions) {
        throw new UnsupportedOperationException("TODO: implement HrisService");
    }

    @Override
    public Division addDivision(String name) {
        throw new UnsupportedOperationException("TODO: implement addDivision");
    }

    @Override
    public Employee addEmployee(String name, int divisionId, int positionId) {
        throw new UnsupportedOperationException("TODO: implement addEmployee");
    }

    @Override
    public void removeEmployee(int employeeId) {
        throw new UnsupportedOperationException("TODO: implement removeEmployee");
    }

    @Override
    public List<Employee> listEmployees() {
        throw new UnsupportedOperationException("TODO: implement listEmployees");
    }

    @Override
    public void reportAttendance(int employeeId, AttendanceStatus status, String reason) {
        throw new UnsupportedOperationException("TODO: implement reportAttendance");
    }

    @Override
    public List<Attendance> listAttendance(int employeeId) {
        throw new UnsupportedOperationException("TODO: implement listAttendance");
    }

    @Override
    public void reportOvertime(int employeeId, int totalMinutes) {
        throw new UnsupportedOperationException("TODO: implement reportOvertime");
    }
}
