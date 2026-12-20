package id.ac.ui.cs.asistensi.repository.file;

import id.ac.ui.cs.asistensi.entity.Division;
import id.ac.ui.cs.asistensi.entity.Manager;
import id.ac.ui.cs.asistensi.exception.FileNotFoundException;
import id.ac.ui.cs.asistensi.service.HrisService;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.Assert.*;

public class FileRepositoryTest {
    @Rule public TemporaryFolder folder = new TemporaryFolder();

    @Test public void reloadReplacesRowsOnlyAfterSuccessfulParsing() throws IOException, FileNotFoundException {
        Path file = folder.newFile("divisions.txt").toPath();
        Files.writeString(file, "1,IT\n");
        var divisions = new FileDivisionRepository(file);
        Files.writeString(file, "1,Sales\ninvalid\n");
        assertThrows(IOException.class, divisions::readFile);
        assertEquals("IT", divisions.findById(1).getName());
        Files.writeString(file, "1,Sales\n");
        divisions.readFile();
        assertEquals("Sales", divisions.findById(1).getName());
    }

    @Test public void updatesPersistToOriginalFiles() throws IOException, FileNotFoundException {
        Path divisionFile = folder.newFile("divisions.txt").toPath();
        Path employeeFile = folder.newFile("employees.txt").toPath();
        Files.writeString(divisionFile, "1,IT\n");
        Files.writeString(employeeFile, "4,IT,STAFF,James\n");
        var divisions = new FileDivisionRepository(divisionFile);
        var employees = new FileEmployeeRepository(employeeFile, divisions);
        Division sales = divisions.add(new Division("Sales"));
        employees.remove(4);
        employees.add(new Manager("Ayu", sales));
        new HrisService(employees, divisions).updateDatabase();

        var savedDivisions = new FileDivisionRepository(divisionFile);
        var savedEmployees = new FileEmployeeRepository(employeeFile, savedDivisions);
        assertNull(savedEmployees.findById(4));
        assertTrue(savedEmployees.findById(5) instanceof Manager);
        assertEquals("Sales", savedEmployees.findById(5).getDivision().getName());
    }

    @Test public void missingFilesThrowHrisException() throws IOException, FileNotFoundException {
        Path missing = Path.of("missing-data.txt");
        assertThrows(FileNotFoundException.class, () -> new FileDivisionRepository(missing));
        var divisions = new FileDivisionRepository(Path.of("divisions.txt"));
        assertThrows(FileNotFoundException.class, () -> new FileEmployeeRepository(missing, divisions));
    }

    @Test public void missingDivisionSkipsOnlyAffectedEmployees() throws IOException, FileNotFoundException {
        var divisions = new FileDivisionRepository(Path.of("divisions-it.txt"));
        Path file = folder.newFile("employees.txt").toPath();
        Files.writeString(file, "1,KOMUNIKASI,STAFF,James\n2,IT,STAFF,Bambang\n");
        var employees = new FileEmployeeRepository(file, divisions);
        assertEquals(1, employees.findAll().size());
        assertEquals("Bambang", employees.findById(2).getName());
    }
}
