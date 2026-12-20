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
        division.assignId(idCounter);
        divisions.add(division);
        return division;
    }

@Override
    public Division findById(int id) {
        return null;
    }

    @Override
    public List<Division> findAll() {
        return this.divisions;
    }
}
