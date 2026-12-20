package id.ac.ui.cs.asistensi.entity;

public class Manager extends Employee {
    public Manager(String name, Division division) {
        super(name, division);
    }
 
    public Position getPosition(){
        return Position.MANAGER;
    } 
}
