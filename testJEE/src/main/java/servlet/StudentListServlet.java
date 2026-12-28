package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.DaoImpl;
import dao.IDao;
import dao.Student;

@WebServlet("/students")
public class StudentListServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final IDao dao = new DaoImpl();

    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html; charset=UTF-8");

        List<Student> students = null;
        try {
            students = dao.getAllStudent();
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (PrintWriter out = resp.getWriter()) {
            out.println("<!DOCTYPE html><html lang='fr'><head><meta charset='UTF-8'><title>Students</title>");
            out.println("<style>");
            out.println("body{font-family:Arial,sans-serif;padding:24px;background:#f8fafc;color:#0f172a;}");
            out.println("table{width:100%;border-collapse:collapse;background:#fff;}");
            out.println("th,td{padding:10px;border:1px solid #cbd5e1;text-align:left;}");
            out.println("th{background:#0f172a;color:#fff;}");
            out.println("input,button{padding:7px 10px;}");
            out.println("</style></head><body>");
            out.println("<h1>Liste des étudiants (Servlet)</h1>");

            out.println("<form method='post' action='" + req.getContextPath() + "/students' style='margin-bottom:16px;'>");
            out.println("<input type='hidden' name='action' value='add'>");
            out.println("<input type='text' name='firstname' placeholder='Prénom' required> ");
            out.println("<input type='text' name='lastname' placeholder='Nom' required> ");
            out.println("<input type='date' name='datebirth' required> ");
            out.println("<button type='submit'>Ajouter</button>");
            out.println("</form>");

            out.println("<table><thead><tr><th>ID</th><th>Prénom</th><th>Nom</th><th>Date naissance</th><th>Action</th></tr></thead><tbody>");
            if (students != null && !students.isEmpty()) {
                for (Student s : students) {
                    out.println("<tr>");
                    out.println("<td>" + s.getId() + "</td>");
                    out.println("<td>" + escapeHtml(s.getFirstname()) + "</td>");
                    out.println("<td>" + escapeHtml(s.getLastname()) + "</td>");
                    out.println("<td>" + (s.getDatebirth() != null ? s.getDatebirth().toString() : "") + "</td>");
                    out.println("<td>");
                    out.println("<form method='post' action='" + req.getContextPath() + "/students' style='display:inline;'>");
                    out.println("<input type='hidden' name='action' value='delete'>");
                    out.println("<input type='hidden' name='id' value='" + s.getId() + "'>");
                    out.println("<button type='submit'>Supprimer</button>");
                    out.println("</form>");
                    out.println("</td></tr>");
                }
            } else {
                out.println("<tr><td colspan='5'>Aucun étudiant.</td></tr>");
            }
            out.println("</tbody></table></body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");

        try {
            if ("delete".equals(action)) {
                String idParam = req.getParameter("id");
                if (idParam != null && !idParam.trim().isEmpty()) {
                    dao.deleteStudent(Integer.parseInt(idParam.trim()));
                }
            } else if ("add".equals(action)) {
                String firstname = req.getParameter("firstname");
                String lastname = req.getParameter("lastname");
                String datebirthParam = req.getParameter("datebirth");

                if (firstname != null && lastname != null && datebirthParam != null && !datebirthParam.trim().isEmpty()) {
                    Student s = new Student();
                    s.setFirstname(firstname.trim());
                    s.setLastname(lastname.trim());
                    s.setDatebirth(Date.valueOf(datebirthParam.trim()));
                    dao.addStudent(s);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        resp.sendRedirect(req.getContextPath() + "/students");
    }
}