
package service;

import java.util.List;
import dao.Student;

public interface IService {

    public void addStudent(Student st);

    public List<Student> getAllStudent();

    public Student getStudentById(int id);

    public void deleteStudent(int id);

    public void updateStudent(int id, Student st);
}
