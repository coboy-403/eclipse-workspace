
package controller;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfWriter;

import model.Student;
import model.StudentMatiere;
import service.StudentService;
import service.StudentMatiereService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/bulletin")
public class BulletinServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private StudentService studentService = new StudentService();
    private StudentMatiereService matiereService =
            new StudentMatiereService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        model.User user = (model.User) session.getAttribute("user");

        if (!"ADMIN".equals(user.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        int studentId;

        try {
            studentId = Integer.parseInt(
                    request.getParameter("studentId"));
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "ID étudiant invalide");
            return;
        }

        Student student = studentService.getStudentById(studentId);

        if (student == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND,
                    "Étudiant introuvable");
            return;
        }

        List<StudentMatiere> matieres =
                matiereService.getMatieresByStudent(studentId);

        if (matieres == null) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            return;
        }

        double moyenne = matiereService.calculerMoyenne(matieres);

        response.setContentType("application/pdf");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=\"bulletin_" + studentId + ".pdf\""
        );

        Document document = new Document();

        try {
            PdfWriter.getInstance(document, response.getOutputStream());
            document.open();

            Font titreFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font normalFont = new Font(Font.HELVETICA, 12);
            Font headerFont = new Font(Font.HELVETICA, 11, Font.BOLD);

            Paragraph titre = new Paragraph(
                    "BULLETIN DE NOTES", titreFont);
            titre.setAlignment(Element.ALIGN_CENTER);
            titre.setSpacingAfter(25);
            document.add(titre);

            document.add(new Paragraph(
                    "Nom : " + student.getLastName(), normalFont));
            document.add(new Paragraph(
                    "Prénom : " + student.getFirstName(), normalFont));

            if (student.getDateBirth() != null) {
                document.add(new Paragraph(
                        "Date de naissance : " +
                        student.getDateBirth(), normalFont));
            }

            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{3, 1, 1, 1});

            ajouterCellule(table, "Matière", headerFont);
            ajouterCellule(table, "Coefficient", headerFont);
            ajouterCellule(table, "Note /20", headerFont);
            ajouterCellule(table, "Résultat", headerFont);

            for (StudentMatiere sm : matieres) {

                table.addCell(sm.getMatiereNom());

                table.addCell(String.valueOf(
                        sm.getCoefficient()));

                String note = sm.getNote() == null
                        ? "Non noté"
                        : String.format("%.2f", sm.getNote());

                table.addCell(note);

                String resultat = sm.getNote() == null
                        ? "-"
                        : sm.getNote() >= 10
                            ? "Validé"
                            : "Non validé";

                table.addCell(resultat);
            }

            document.add(table);

            document.add(new Paragraph(" "));

            Paragraph moyennePara = new Paragraph(
                    String.format("Moyenne générale : %.2f / 20",
                            moyenne),
                    new Font(Font.HELVETICA, 14, Font.BOLD));

            moyennePara.setAlignment(Element.ALIGN_RIGHT);
            document.add(moyennePara);

            document.close();

        } catch (Exception e) {
            if (document.isOpen()) {
                document.close();
            }
            throw new ServletException(
                    "Erreur lors de la génération du bulletin PDF", e);
        }
    }

    private void ajouterCellule(PdfPTable table,
                                String texte,
                                Font font) {

        PdfPCell cell = new PdfPCell(new Phrase(texte, font));
        cell.setPadding(8);
        table.addCell(cell);
    }
}
