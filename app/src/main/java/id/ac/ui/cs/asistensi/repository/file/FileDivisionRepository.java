package id.ac.ui.cs.asistensi.repository.file;

import id.ac.ui.cs.asistensi.exception.FileNotFoundException;
import id.ac.ui.cs.asistensi.repository.IReadableRepository;
import id.ac.ui.cs.asistensi.repository.IWritableRepository;
import id.ac.ui.cs.asistensi.repository.memory.DivisionRepository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Scanner;

public class FileDivisionRepository extends DivisionRepository implements IReadableRepository, IWritableRepository {
    private final Path file;

    public FileDivisionRepository(Path file) throws IOException, FileNotFoundException {
        this.file = file;
        readFile();
    }

    @Override
    public void updateDatabase() throws IOException {
        // TODO: Write divisions to the file.
    }

    @Override
    public final void readFile() throws IOException, FileNotFoundException {
        try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                // TODO: Parse id,division and add the division to the repository.
            }
            if (scanner.ioException() != null) throw scanner.ioException();
        } catch (NoSuchFileException ex) {
            throw new FileNotFoundException("File not found: " + file);
        }
    }
}
