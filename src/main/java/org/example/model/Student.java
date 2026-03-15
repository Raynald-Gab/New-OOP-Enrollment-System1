package org.example.model;


public class Student extends Person {

    private String Sprogram;

    public Student() {
    }

    public Student(String Name, int ID) {
        super(Name, ID);
    }

    // Inayos natin ito: Sini-save na natin yung Sprogram!
    public Student(String Name, int ID, String Sprogram) {
        super(Name, ID);
        this.Sprogram = Sprogram;
    }

    public String getSprogram() {
        return Sprogram;
    }

    public void setSprogram(String Sprogram) {
        this.Sprogram = Sprogram;
    }

    public void mainTask() {
        System.out.println("Studies");
    }

    // Inayos din natin ito para kumpleto ang details pag na-print!
    @Override
    public String toString() {
        return "ID: " + getID() + " | Name: " + getName() + " | Program: " + Sprogram;
    }
}