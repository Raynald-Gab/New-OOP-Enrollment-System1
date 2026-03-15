package org.example.model;

public class Student extends Person{


    private String program;

    public Student(String Name, int ID) {
        super(Name, ID);
    }

    public Student(String Name, int ID, String Sprogram) {
        super(Name, ID);
    }

    public String getSprogram(){
        return program;
    }

    public void setSprogram(String Sprogram){
        this.program = Sprogram;
    }
    @Override
    public String toString() {
        return "ID: " + getID() + " - Name: " + getName();
    }
}
