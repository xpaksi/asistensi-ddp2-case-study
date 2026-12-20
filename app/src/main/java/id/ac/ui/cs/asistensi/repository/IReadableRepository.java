package id.ac.ui.cs.asistensi.repository;

import id.ac.ui.cs.asistensi.exception.FileNotFoundException;

import java.io.IOException;

public interface IReadableRepository {
    void readFile() throws IOException, FileNotFoundException;
}
