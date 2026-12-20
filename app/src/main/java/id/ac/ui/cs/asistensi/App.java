package id.ac.ui.cs.asistensi;

import id.ac.ui.cs.asistensi.entity.AttendanceStatus;
import id.ac.ui.cs.asistensi.entity.Employee;
import id.ac.ui.cs.asistensi.exception.FileNotFoundException;
import id.ac.ui.cs.asistensi.repository.file.FileDivisionRepository;
import id.ac.ui.cs.asistensi.repository.file.FileEmployeeRepository;
import id.ac.ui.cs.asistensi.service.HrisService;
import id.ac.ui.cs.asistensi.service.IHrisService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class App {
    private final IHrisService service;
    private final Scanner input;

    App(IHrisService service, Scanner input) {
        this.service = service;
        this.input = input;
    }

    public static void main(String[] args) {
        try {
            var divisions = new FileDivisionRepository(Path.of("divisions-it.txt"));
            var employees = new FileEmployeeRepository(Path.of("employees.txt"), divisions);
            new App(new HrisService(employees, divisions), new Scanner(System.in)).run();
        } catch (FileNotFoundException | IOException ex) {
            System.err.println("Cannot load HRIS data: " + ex.getMessage());
        }
    }

    void run() {
        while (true) {
            System.out.println("""
                    === HRIS Application ===
                    1. Add
                    2. Remove Employee
                    3. List Employees
                    4. Attendance Report
                    5. Overtime Report
                    6. Print Attendance
                    7. Update Database
                    0. Exit""");
            try {
                switch (number("Choice")) {
                    case 0 -> { return; }
                    case 1 -> add();
                    case 2 -> service.removeEmployee(number("Employee ID"));
                    case 3 -> {
                        for (Employee e : service.listEmployees()) {
                            System.out.printf("%d | %s | %s | %s%n", e.getId(), e.getName(),
                                    e.getDivision().getName(), e.getPosition());
                        }
                        continue;
                    }
                    case 4 -> attendance();
                    case 5 -> service.reportOvertime(number("Employee ID"), number("Overtime minutes"));
                    case 6 -> {
                        printAttendance();
                        continue;
                    }
                    case 7 -> {
                        service.updateDatabase();
                        System.out.println("Divisions and employees saved.");
                        continue;
                    }
                    default -> throw new IllegalArgumentException("Choose 0 through 7.");
                }
                System.out.println("Done.");
            } catch (IOException ex) {
                System.out.println("Could not save database: " + ex.getMessage());
            } catch (NoSuchElementException endOfInput) {
                return;
            } catch (NumberFormatException ex) {
                System.out.println("Enter a whole number.");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private void add() {
        switch (number("1. Add Division\n2. Add Employee\nChoice")) {
            case 1 -> System.out.println("Division ID: " + service.addDivision(text("Division name")).getId());
            case 2 -> {
                Employee employee = service.addEmployee(text("Employee name"), number("Division ID"),
                        number("Position ID (1 Staff, 2 Manager, 3 Head of Division)"));
                System.out.println("Employee ID: " + employee.getId());
            }
            default -> throw new IllegalArgumentException("Choose 1 or 2.");
        }
    }

    private void attendance() {
        int id = number("Employee ID");
        switch (number("1. Attend\n2. Not Attend\nChoice")) {
            case 1 -> service.reportAttendance(id, AttendanceStatus.ATTEND, null);
            case 2 -> service.reportAttendance(id, AttendanceStatus.NOT_ATTEND, text("Reason"));
            default -> throw new IllegalArgumentException("Choose 1 or 2.");
        }
    }

    private void printAttendance() {
        var records = service.listAttendance(number("Employee ID"));
        if (records.isEmpty()) {
            System.out.println("No attendance records.");
            return;
        }
        for (int i = 0; i < records.size(); i++) {
            var record = records.get(i);
            String reason = record.getReason();
            System.out.printf("Day %d | %s | Reason: %s%n", i + 1, record.getStatus(),
                    reason == null || reason.isBlank() ? "-" : reason);
        }
    }

    private String text(String prompt) {
        System.out.print(prompt + ": ");
        return input.nextLine().strip();
    }

    private int number(String prompt) {
        return Integer.parseInt(text(prompt));
    }
}
