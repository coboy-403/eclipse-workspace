package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.Matiere;
import model.StudentMatiere;
import model.User;
import service.MatiereService;
import service.StudentMatiereService;

@WebServlet("/student-matieres")
public class StudentMatiereServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MatiereService matiereService = new MatiereService();
    private StudentMatiereService studentMatiereService =
            new StudentMatiereService();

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

        try {
            int studentId = Integer.parseInt(
                    request.getParameter("studentId"));

            List<StudentMatiere> studentMatieres =
                    studentMatiereService.getMatieresByStudent(studentId);

            List<Matiere> allMatieres = matiereService.getAllMatieres();

            Double moyenne =
                    studentMatiereService.calculerMoyenne(studentMatieres);

            request.setAttribute("studentId", studentId);
            request.setAttribute("studentMatieres", studentMatieres);
            request.setAttribute("allMatieres", allMatieres);
            request.setAttribute("moyenne", moyenne);

            request.getRequestDispatcher("/admin/student-matieres.jsp")
                   .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/students");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {
            int studentId = Integer.parseInt(
                    request.getParameter("studentId"));

            if ("add".equals(action)) {

                int matiereId = Integer.parseInt(
                        request.getParameter("matiereId"));

                String coeffText = request.getParameter("coefficient");
                double coefficient = (coeffText == null || coeffText.trim().isEmpty())
                        ? 1.0 : Double.parseDouble(coeffText.trim().replace(',', '.'));

                studentMatiereService.addMatiere(studentId, matiereId, coefficient);

            } else if ("update".equals(action)) {

                int matiereId = Integer.parseInt(
                        request.getParameter("matiereId"));

                String noteText = request.getParameter("note");
                Double note = (noteText == null || noteText.trim().isEmpty())
                        ? null : Double.parseDouble(noteText.trim().replace(',', '.'));

                String coeffText = request.getParameter("coefficient");
                double coefficient = (coeffText == null || coeffText.trim().isEmpty())
                        ? 1.0 : Double.parseDouble(coeffText.trim().replace(',', '.'));

                studentMatiereService.updateNoteAndCoeff(
                        studentId, matiereId, note, coefficient);

            } else if ("delete".equals(action)) {

                int matiereId = Integer.parseInt(
                        request.getParameter("matiereId"));

                studentMatiereService.deleteMatiere(studentId, matiereId);
            }

            response.sendRedirect(request.getContextPath()
                    + "/student-matieres?studentId=" + studentId);

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/students");
        } catch (Exception e) {
            e.printStackTrace();
            String studentIdParam = request.getParameter("studentId");
            if (studentIdParam != null && !studentIdParam.trim().isEmpty()) {
                response.sendRedirect(request.getContextPath()
                        + "/student-matieres?studentId=" + studentIdParam);
            } else {
                response.sendRedirect(request.getContextPath() + "/students");
            }
        }
    }
}