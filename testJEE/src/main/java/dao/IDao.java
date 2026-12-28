package dao;

import java.util.List;

public interface IDao {

    void addStudent(Student st);

    List<Student> getAllStudent();

    Student getStudentById(int id);

    void deleteStudent(int id);

    void updateStudent(int id, Student st);
}