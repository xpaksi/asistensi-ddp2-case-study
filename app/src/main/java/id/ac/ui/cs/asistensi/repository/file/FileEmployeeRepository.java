package id.ac.ui.cs.asistensi.repository.file;

import id.ac.ui.cs.asistensi.exception.FileNotFoundException;
import id.ac.ui.cs.asistensi.repository.IDivisionRepository;
import id.ac.ui.cs.asistensi.repository.IReadableRepository;
import id.ac.ui.cs.asistensi.repository.IWritableRepository;
import id.ac.ui.cs.asistensi.repository.memory.EmployeeRepository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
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
        // TODO: Write employees to the file.
    }

    @Override
    public final void readFile() throws IOException, FileNotFoundException {
        try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                // TODO: Parse id,division,position,name and add the employee to the repository.
            }
            if (scanner.ioException() != null) throw scanner.ioException();
        } catch (NoSuchFileException ex) {
            throw new FileNotFoundException("File not found: " + file);
        }
    }
}
