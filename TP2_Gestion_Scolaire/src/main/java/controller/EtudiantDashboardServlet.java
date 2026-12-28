
package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.User;
import model.Student;
import model.StudentMatiere;
import service.StudentService;
import service.StudentMatiereService;

@WebServlet("/etudiant/dashboard")
public class EtudiantDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private StudentService studentService = new StudentService();
    private StudentMatiereService matiereService =
            new StudentMatiereService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (user == null || !"ETUDIANT".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Student student = studentService.getStudentByUserId(user.getId());

        if (student == null) {
            request.setAttribute("error",
                    "Aucun profil étudiant n'est associé à ce compte.");
            request.getRequestDispatcher("/etudiant/dashboard.jsp")
                   .forward(request, response);
            return;
        }

        List<StudentMatiere> matieres =
                matiereService.getMatieresByStudent(student.getId());

        double moyenne = matiereService.calculerMoyenne(matieres);

        request.setAttribute("student", student);
        request.setAttribute("matieres", matieres);
        request.setAttribute("moyenne", moyenne);

        request.getRequestDispatcher("/etudiant/dashboard.jsp")
               .forward(request, response);
    }
}
