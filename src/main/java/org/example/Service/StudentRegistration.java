package org.example.Service;

import org.example.model.Student;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentRegistration {

    Scanner scanner = new Scanner(System.in);
    public ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
    }

    public void DisplayStudent(){
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void updateStudent(Student student) {
        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getID() == student.getID()) {
                students.set(i, student);
                break;
            }
        }
    }
}
