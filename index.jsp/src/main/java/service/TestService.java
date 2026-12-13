package service;

import java.sql.Date;
import java.util.List;
import dao.Student;

public class TestService {
    public static void main(String[] args) {
        IService service = new ServiceImp();

        // 1. Test ajout (INSERT)
        Student st = new Student("Amine", "El jbary", Date.valueOf("2002-05-15"));
        service.addStudent(st);
        System.out.println("Student added!");

        // 2. Test affichage (SELECT)
        List<Student> students = service.getAllStudent();
        for (Student s : students) {
            System.out.println(s);
        }
    }
}