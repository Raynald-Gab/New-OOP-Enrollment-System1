    package org.example.Service;

    import org.example.model.Course;
    import org.example.model.Student;

    public class Maincode {

        public static void main(String[] args) {

            StudentRegistration registrar = new StudentRegistration();

            registrar.addStudent(new Student("Cardo Dalisay", 101, "BSIT"));
            registrar.addStudent(new Student("Liza Soberano", 102, "BSCS"));
            registrar.addStudent(new Student("Nadine Lustre", 103, "BSIS"));

            System.out.println("Original List");
            registrar.DisplayStudent();

            registrar.updateStudent(new Student("Nadine Reid", 103, "BSIS"));

            System.out.println("After Update");
            registrar.DisplayStudent();

            Course courseJava = new Course("CS101", "Java Programming", "BSCS");
            Course courseDb = new Course("IT202", "Database Management", "BSIT");
            Course courseWeb = new Course("IS303", "Web Development", "BSIS");

            System.out.println("\nCreated Courses: " + courseJava.getCourseName() + ", " + courseDb.getCourseName() + ", " + courseWeb.getCourseName());
        }}