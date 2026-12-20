package id.ac.ui.cs.asistensi.repository;

import id.ac.ui.cs.asistensi.entity.Employee;

import java.util.List;

public interface IEmployeeRepository {
    Employee add(Employee employee);
    Employee findById(int id);
    Employee findByName(String name);
    List<Employee> findAll();
    void remove(int id);

}
