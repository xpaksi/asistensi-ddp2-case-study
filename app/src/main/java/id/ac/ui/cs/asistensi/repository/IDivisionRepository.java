package id.ac.ui.cs.asistensi.repository;

import id.ac.ui.cs.asistensi.entity.Division;

import java.util.List;

public interface IDivisionRepository{
    Division add(Division division);
    Division findByName(String name);
    Division findById(int id);
    List<Division> findAll();
}
