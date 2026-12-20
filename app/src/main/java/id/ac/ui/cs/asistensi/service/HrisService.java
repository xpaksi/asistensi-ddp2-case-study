package id.ac.ui.cs.asistensi.service;

import id.ac.ui.cs.asistensi.behavior.IOvertimeEligible;
import id.ac.ui.cs.asistensi.entity.Attendance;
import id.ac.ui.cs.asistensi.entity.AttendanceStatus;
import id.ac.ui.cs.asistensi.entity.Division;
import id.ac.ui.cs.asistensi.entity.Employee;
import id.ac.ui.cs.asistensi.entity.Head;
import id.ac.ui.cs.asistensi.entity.Manager;
import id.ac.ui.cs.asistensi.entity.Staff;
import id.ac.ui.cs.asistensi.repository.IDivisionRepository;
import id.ac.ui.cs.asistensi.repository.IEmployeeRepository;
import id.ac.ui.cs.asistensi.repository.IWritableRepository;

import java.io.IOException;
import java.util.List;

public class HrisService implements IHrisService {
    private final IEmployeeRepository employees;
    private final IDivisionRepository divisions;

    public HrisService(IEmployeeRepository employees, IDivisionRepository divisions) {
        this.employees = employees;
        this.divisions = divisions;
    }

    @Override
    public void updateDatabase() throws IOException {
        if (!(divisions instanceof IWritableRepository divisionWriter)
                || !(employees instanceof IWritableRepository employeeWriter)) {
            throw new IllegalStateException("Both repositories must support saving.");
        }
        divisionWriter.updateDatabase();
        employeeWriter.updateDatabase();
    }

    @Override
    public Division addDivision(String name) {
        String divisionName = requireName(name);
        if (divisions.findByName(divisionName) != null) {
            throw new IllegalArgumentException("Duplicate division: " + divisionName);
        }
        return divisions.add(new Division(divisionName));
    }

    @Override
    public Employee addEmployee(String name, int divisionId, int positionId) {
        String employeeName = requireName(name);
        Division division = divisions.findById(divisionId);
        if (division == null) {
            throw new IllegalArgumentException("Division " + divisionId + " does not exist.");
        }

        Employee employee = switch (positionId) {
            case 1 -> new Staff(employeeName, division);
            case 2 -> {
                checkCapacity(divisionId, Manager.class, 2);
                yield new Manager(employeeName, division);
            }
            case 3 -> {
                checkCapacity(divisionId, Head.class, 1);
                yield new Head(employeeName, division);
            }
            default -> throw new IllegalArgumentException("Position ID must be 1, 2, or 3.");
        };
        return employees.add(employee);
    }

    private void checkCapacity(int divisionId, Class<? extends Employee> role, int limit) {
        int count = 0;
        for (Employee employee : employees.findAll()) {
            if (employee.getDivision().getId() == divisionId && role.isInstance(employee)) {
                count++;
            }
        }
        if (count >= limit) {
            throw new IllegalArgumentException(role.getSimpleName() + " limit reached for division " + divisionId + ".");
        }
    }

    private String requireName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (name.contains(",") || name.contains("\n") || name.contains("\r")) {
            throw new IllegalArgumentException("Names cannot contain commas or line breaks.");
        }
        return name.strip();
    }

    private Employee requireEmployee(int employeeId) {
        Employee employee = employees.findById(employeeId);
        if (employee == null) {
            throw new IllegalArgumentException("Employee " + employeeId + " does not exist.");
        }
        return employee;
    }

    @Override
    public void removeEmployee(int employeeId) {
        requireEmployee(employeeId);
        employees.remove(employeeId);
    }

    @Override
    public List<Employee> listEmployees() {
        return List.copyOf(employees.findAll());
    }

    @Override
    public void reportAttendance(int employeeId, AttendanceStatus status, String reason) {
        Employee employee = requireEmployee(employeeId);
        if (status == null) {
            throw new IllegalArgumentException("Attendance status is required.");
        }
        if (status == AttendanceStatus.NOT_ATTEND && (reason == null || reason.isBlank())) {
            throw new IllegalArgumentException("A reason is required for an absence.");
        }
        employee.reportAttendance(status, reason);
    }

    @Override
    public List<Attendance> listAttendance(int employeeId) {
        return requireEmployee(employeeId).getAttendances();
    }

    @Override
    public void reportOvertime(int employeeId, int totalMinutes) {
        Employee employee = requireEmployee(employeeId);
        if (totalMinutes <= 0) {
            throw new IllegalArgumentException("Overtime minutes must be greater than zero.");
        }
        IOvertimeEligible eligible = (IOvertimeEligible) employee;
        eligible.reportOvertime(totalMinutes);
    }
}
