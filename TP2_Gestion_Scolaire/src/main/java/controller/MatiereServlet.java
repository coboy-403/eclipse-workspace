package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import model.User;
import model.Matiere;
import service.MatiereService;

@WebServlet("/matieres")
public class MatiereServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MatiereService service = new MatiereService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (!"ADMIN".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.setAttribute("matieres", service.getAllMatieres());

        request.getRequestDispatcher("/admin/gestion-matieres.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        User user = (User) session.getAttribute("user");

        if (!"ADMIN".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {

            if ("add".equals(action)) {

                String nom = request.getParameter("nom");

                Matiere matiere = new Matiere(nom);

                service.addMatiere(matiere);

            } else if ("update".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));
                String nom = request.getParameter("nom");

                Matiere matiere = new Matiere(id, nom);

                service.updateMatiere(matiere);

            } else if ("delete".equals(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                service.deleteMatiere(id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect(request.getContextPath() + "/matieres");
    }
}
