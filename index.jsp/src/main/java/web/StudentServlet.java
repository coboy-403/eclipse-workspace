package web;

import java.io.IOException;
import java.sql.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.Student;
import service.IService;
import service.ServiceImp;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private IService service = new ServiceImp();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            service.deleteStudent(id);
            response.sendRedirect("students");
            return;
        } else if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Student stEdit = service.getStudentById(id);
            request.setAttribute("studentEdit", stEdit);
        }

        List<Student> list = service.getAllStudent();
        request.setAttribute("students", list);
        request.getRequestDispatcher("students.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String idStr = request.getParameter("id");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String dateBirthStr = request.getParameter("dateBirth");

        Student st = new Student(firstName, lastName, Date.valueOf(dateBirthStr));

        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);
            service.updateStudent(id, st);
        } else {
            service.addStudent(st);
        }

        response.sendRedirect("students");
    }
}