package id.ac.ui.cs.asistensi.entity;

public class Head extends Employee {
    public Head(String name, Division division) {
        super(name, division);
    }
 
    public Position getPosition(){
        return Position.HEAD;
    }
}
