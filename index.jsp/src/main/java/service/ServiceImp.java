
package service;

import java.util.List;
import dao.DaoImpl;
import dao.IDao;
import dao.Student;

public class ServiceImp implements IService {

    private IDao dao = new DaoImpl();

    @Override
    public void addStudent(Student st) {
        dao.addStudent(st);
    }

    @Override
    public List<Student> getAllStudent() {
        return dao.getAllStudent();
    }

    @Override
    public Student getStudentById(int id) {
        return dao.getStudentById(id);
    }

    @Override
    public void deleteStudent(int id) {
        dao.deleteStudent(id);
    }

    @Override
    public void updateStudent(int id, Student st) {
        dao.updateStudent(id, st);
    }
}
