package id.ac.ui.cs.asistensi.repository.memory;

import id.ac.ui.cs.asistensi.entity.Employee;
import id.ac.ui.cs.asistensi.repository.IEmployeeRepository;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository implements IEmployeeRepository {
    private List<Employee> employees;
    private int idCounter = 1;
    
    public EmployeeRepository(){
        employees = new ArrayList<>();
    }

    @Override
    public Employee add(Employee employee) {
        return addWithId(employee, idCounter);
    }

    protected Employee addWithId(Employee employee, int id) {
        if (findById(id) != null) {
            throw new IllegalArgumentException("Duplicate employee ID: " + id);
        }
        employee.assignId(id);
        idCounter = Math.max(idCounter, id + 1);
        employees.add(employee);
        return employee;
    }

    @Override
    public Employee findByName(String name) {
        for (Employee employee : employees) {
            if (employee.getName().equals(name)) return employee;
        }
        return null;
    }

    @Override
    public Employee findById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    @Override
    public void remove(int id) {
        for (int i = 0; i < this.employees.size(); i++){
            if(employees.get(i).getId() == id){
                employees.remove(i);
                return;
            }
        }
    }

    @Override
    public List<Employee> findAll() {
        return this.employees;
    }
}
