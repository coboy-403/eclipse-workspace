
package service;

import dao.StudentDao;
import model.Student;

import java.util.List;

public class StudentService {

    private StudentDao dao = new StudentDao();

    public List<Student> getAllStudents() {
        return dao.findAll();
    }

    public Student getStudentById(int id) {
        if (id <= 0) {
            return null;
        }
        return dao.findById(id);
    }

    public Student getStudentByUserId(int userId) {
        if (userId <= 0) {
            return null;
        }
        return dao.findByUserId(userId);
    }

    public boolean addStudent(Student student) {
        if (student == null ||
            student.getFirstName() == null ||
            student.getFirstName().trim().isEmpty() ||
            student.getLastName() == null ||
            student.getLastName().trim().isEmpty()) {
            return false;
        }

        return dao.add(student);
    }

    public boolean updateStudent(Student student) {
        if (student == null || student.getId() <= 0) {
            return false;
        }

        return dao.update(student);
    }

    public boolean deleteStudent(int id) {
        if (id <= 0) {
            return false;
        }

        return dao.delete(id);
    }
}
