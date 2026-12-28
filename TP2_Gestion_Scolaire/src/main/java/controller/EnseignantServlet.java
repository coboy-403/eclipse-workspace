package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.EnseignantDao;
import model.Enseignant;

@WebServlet("/admin/enseignants")
public class EnseignantServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private EnseignantDao dao;

    @Override
    public void init() throws ServletException {
        dao = new EnseignantDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.delete(id);
            response.sendRedirect(request.getContextPath() + "/admin/enseignants");
            return;
        }
        if ("edit".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            request.setAttribute("enseignantEdit", dao.findById(id));
        }
        List<Enseignant> enseignants = dao.findAll();
        request.setAttribute("enseignants", enseignants);
        request.getRequestDispatcher("/admin/enseignants.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String idParam = request.getParameter("id");
        Enseignant e = new Enseignant();
        e.setFirstname(request.getParameter("firstname"));
        e.setLastname(request.getParameter("lastname"));
        e.setEmail(request.getParameter("email"));
        e.setSpecialite(request.getParameter("specialite"));

        if (idParam == null || idParam.isBlank()) {
            dao.insert(e);
        } else {
            e.setId(Integer.parseInt(idParam));
            dao.update(e);
        }

        response.sendRedirect(request.getContextPath() + "/admin/enseignants");
    }
}