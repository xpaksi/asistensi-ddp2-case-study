package id.ac.ui.cs.asistensi.repository.memory;

import id.ac.ui.cs.asistensi.entity.Division;
import id.ac.ui.cs.asistensi.repository.IDivisionRepository;

import java.util.ArrayList;
import java.util.List;

public class DivisionRepository implements IDivisionRepository {
    private int idCounter = 1;
    private List<Division> divisions;
    
    public DivisionRepository(){
        divisions = new ArrayList<>();
    }

    @Override
    public Division add(Division division) {
        return addWithId(division, idCounter);
    }

    protected Division addWithId(Division division, int id) {
        if (findById(id) != null) {
            throw new IllegalArgumentException("Duplicate division ID: " + id);
        }
        division.assignId(id);
        idCounter = Math.max(idCounter, id + 1);
        divisions.add(division);
        return division;
    }

    @Override
    public Division findByName(String name) {
        for (Division division : divisions) {
            if (division.getName().equals(name)) return division;
        }
        return null;
    }

    @Override
    public Division findById(int id) {
        for (Division division : divisions) {
            if (division.getId() == id) return division;
        }
        return null;
    }

    @Override
    public List<Division> findAll() {
        return this.divisions;
    }
}
