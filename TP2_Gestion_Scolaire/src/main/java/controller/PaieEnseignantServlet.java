package controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.PaieEnseignantDao;
import model.Enseignant;
import model.PaieEnseignant;

@WebServlet("/admin/paie-enseignants")
public class PaieEnseignantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final PaieEnseignantDao paieDao = new PaieEnseignantDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        List<Enseignant> enseignants = paieDao.getAllEnseignants();
        List<PaieEnseignant> details = paieDao.getDetailsPaie();

        req.setAttribute("enseignants", enseignants);
        req.setAttribute("details", details);

        String selectedId = req.getParameter("enseignantId");
        if (selectedId != null && !selectedId.trim().isEmpty()) {
            req.setAttribute("selectedEnseignantId", selectedId.trim());
        }

        req.getRequestDispatcher("/admin/paie-enseignants.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");

        int enseignantId = Integer.parseInt(req.getParameter("enseignantId"));
        int matiereId = Integer.parseInt(req.getParameter("matiereId"));
        double heures = Double.parseDouble(req.getParameter("heures"));

        String tarifParam = req.getParameter("tarif");
        Double tarif = (tarifParam == null || tarifParam.trim().isEmpty())
                ? null
                : Double.parseDouble(tarifParam.trim());

        paieDao.upsertHeures(enseignantId, matiereId, heures, tarif);
        resp.sendRedirect(req.getContextPath() + "/admin/paie-enseignants");
    }
}