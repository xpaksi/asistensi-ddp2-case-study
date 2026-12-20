package id.ac.ui.cs.asistensi.entity;

public class Division {
    private int id;
    private final String name;

    public Division(String name) {
        this.name = name;
    }

    public void assignId(int id) {
        if (this.id != 0 || id <= 0) {
            throw new IllegalStateException("A positive ID can only be assigned once.");
        }
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
