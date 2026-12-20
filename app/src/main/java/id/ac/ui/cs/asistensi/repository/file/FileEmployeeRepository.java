package id.ac.ui.cs.asistensi.repository.file;

import id.ac.ui.cs.asistensi.entity.*;
import id.ac.ui.cs.asistensi.exception.FileNotFoundException;
import id.ac.ui.cs.asistensi.repository.IDivisionRepository;
import id.ac.ui.cs.asistensi.repository.IReadableRepository;
import id.ac.ui.cs.asistensi.repository.IWritableRepository;
import id.ac.ui.cs.asistensi.repository.memory.EmployeeRepository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class FileEmployeeRepository extends EmployeeRepository implements IReadableRepository, IWritableRepository {
    private final Path file;
    private final IDivisionRepository divisions;

    public FileEmployeeRepository(Path file, IDivisionRepository divisions)
            throws IOException, FileNotFoundException {
        this.file = file;
        this.divisions = divisions;
        readFile();
    }

    @Override
    public void updateDatabase() throws IOException {
        try (var writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            for (Employee employee : findAll()) {
                writer.write(employee.getId() + "," + employee.getDivision().getName() + ","
                        + employee.getPosition() + "," + employee.getName());
                writer.newLine();
            }
        }
    }

    @Override
    public final void readFile() throws IOException, FileNotFoundException {
        var ids = new ArrayList<Integer>();
        var employees = new ArrayList<Employee>();
        int lineNumber = 0;
        try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lineNumber++;
                if (line.isBlank()) continue;

                String[] fields = line.split(",", -1);
                if (fields.length != 4 || fields[3].isBlank()) {
                    throw new IllegalArgumentException("Expected id,division,position,name.");
                }
                int id = Integer.parseInt(fields[0].strip());
                if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
                String divisionName = fields[1].strip();
                Division division = divisions.findByName(divisionName);
                if (division == null) {
                    System.err.printf("%s:%d: Division with name '%s' not found. Skipping employee ID %d.%n",
                            file, lineNumber, divisionName, id);
                    continue;
                }
                String name = fields[3].strip();
                Employee employee = switch (Position.valueOf(fields[2].strip())) {
                    case STAFF -> new Staff(name, division);
                    case MANAGER -> new Manager(name, division);
                    case HEAD -> new Head(name, division);
                };
                if (ids.contains(id)) {
                    throw new IllegalArgumentException("Duplicate employee ID: " + id);
                }
                ids.add(id);
                employees.add(employee);
            }
            if (scanner.ioException() != null) throw scanner.ioException();
        } catch (NoSuchFileException ex) {
            throw new FileNotFoundException("File not found: " + file);
        } catch (IllegalArgumentException ex) {
            throw new IOException(file + ":" + lineNumber + ": " + ex.getMessage(), ex);
        }
        findAll().clear();
        for (int i = 0; i < ids.size(); i++) {
            addWithId(employees.get(i), ids.get(i));
        }
    }
}
