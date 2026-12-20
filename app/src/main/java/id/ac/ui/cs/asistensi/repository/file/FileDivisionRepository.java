package id.ac.ui.cs.asistensi.repository.file;

import id.ac.ui.cs.asistensi.entity.Division;
import id.ac.ui.cs.asistensi.exception.FileNotFoundException;
import id.ac.ui.cs.asistensi.repository.IReadableRepository;
import id.ac.ui.cs.asistensi.repository.IWritableRepository;
import id.ac.ui.cs.asistensi.repository.memory.DivisionRepository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Scanner;

public class FileDivisionRepository extends DivisionRepository implements IReadableRepository, IWritableRepository {
    private final Path file;

    public FileDivisionRepository(Path file) throws IOException, FileNotFoundException {
        this.file = file;
        readFile();
    }

    @Override
    public void updateDatabase() throws IOException {
        try (var writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            for (Division division : findAll()) {
                writer.write(division.getId() + "," + division.getName());
                writer.newLine();
            }
        }
    }

    @Override
    public final void readFile() throws IOException, FileNotFoundException {
        var ids = new ArrayList<Integer>();
        var names = new ArrayList<String>();
        int lineNumber = 0;
        try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                lineNumber++;
                if (line.isBlank()) continue;

                String[] fields = line.split(",", -1);
                if (fields.length != 2 || fields[1].isBlank()) {
                    throw new IllegalArgumentException("Expected id,division.");
                }
                int id = Integer.parseInt(fields[0].strip());
                if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
                String name = fields[1].strip();
                if (names.contains(name)) {
                    throw new IllegalArgumentException("Duplicate division: " + name);
                }
                if (ids.contains(id)) {
                    throw new IllegalArgumentException("Duplicate division ID: " + id);
                }
                ids.add(id);
                names.add(name);
            }
            if (scanner.ioException() != null) throw scanner.ioException();
        } catch (NoSuchFileException ex) {
            throw new FileNotFoundException("File not found: " + file);
        } catch (IllegalArgumentException ex) {
            throw new IOException(file + ":" + lineNumber + ": " + ex.getMessage(), ex);
        }
        findAll().clear();
        for (int i = 0; i < ids.size(); i++) {
            addWithId(new Division(names.get(i)), ids.get(i));
        }
    }
}
