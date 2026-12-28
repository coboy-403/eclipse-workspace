
package controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.Student;
import model.User;
import service.StudentService;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private StudentService service = new StudentService();

    private boolean isAdmin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        if (session == null) return false;

        User user = (User) session.getAttribute("user");

        return user != null && "ADMIN".equals(user.getRole());
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        List<Student> students = service.getAllStudents();
        request.setAttribute("students", students);

        request.getRequestDispatcher("/admin/students.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");

        try {
            if ("add".equals(action)) {

                String firstName = request.getParameter("firstName");
                String lastName = request.getParameter("lastName");
                String dateText = request.getParameter("dateBirth");

                Date dateBirth = (dateText == null || dateText.isEmpty())
                        ? null : Date.valueOf(dateText);

                Student student = new Student(firstName, lastName, dateBirth);
                service.addStudent(student);

            } else if ("update".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));
                String firstName = request.getParameter("firstName");
                String lastName = request.getParameter("lastName");
                String dateText = request.getParameter("dateBirth");

                Date dateBirth = (dateText == null || dateText.isEmpty())
                        ? null : Date.valueOf(dateText);

                Student student = new Student(id, firstName, lastName, dateBirth);
                service.updateStudent(student);

            } else if ("delete".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));
                service.deleteStudent(id);
            }

        } catch (IllegalArgumentException e) {
            request.setAttribute("error", "Données invalides.");
            doGet(request, response);
            return;
        }

        response.sendRedirect(request.getContextPath() + "/students");
    }
}
