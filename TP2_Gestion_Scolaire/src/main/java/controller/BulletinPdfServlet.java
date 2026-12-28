package controller;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import model.Student;
import model.StudentMatiere;
import model.User;
import service.StudentMatiereService;
import service.StudentService;

@WebServlet("/etudiant/bulletin.pdf")
public class BulletinPdfServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentService studentService = new StudentService();
    private final StudentMatiereService matiereService = new StudentMatiereService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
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
            response.sendError(HttpServletResponse.SC_NOT_FOUND,
                    "Aucun profil étudiant n'est associé à ce compte.");
            return;
        }

        List<StudentMatiere> matieres = matiereService.getMatieresByStudent(student.getId());
        double moyenne = matiereService.calculerMoyenne(matieres);

        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
                "attachment; filename=\"bulletin_" + student.getId() + ".pdf\"");

        try (OutputStream out = response.getOutputStream()) {
            Document doc = new Document(PageSize.A4, 36, 36, 36, 36);
            PdfWriter.getInstance(doc, out);
            doc.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Font boldFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

            Paragraph title = new Paragraph("BULLETIN DE NOTES", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(14f);
            doc.add(title);

            doc.add(new Paragraph(
                    "Étudiant : " + safe(student.getFirstName()) + " " + safe(student.getLastName()),
                    normalFont));
            doc.add(new Paragraph(
                    "Date de naissance : " + (student.getDateBirth() == null
                            ? "Non renseignée" : student.getDateBirth().toString()),
                    normalFont));

            Paragraph spacer = new Paragraph(" ", normalFont);
            spacer.setSpacingAfter(8f);
            doc.add(spacer);

            PdfPTable table = new PdfPTable(3);
            table.setWidthPercentage(100f);
            table.setWidths(new float[]{5f, 2f, 2f});

            addHeaderCell(table, "Matière", boldFont);
            addHeaderCell(table, "Coefficient", boldFont);
            addHeaderCell(table, "Note / 20", boldFont);

            if (matieres != null && !matieres.isEmpty()) {
                for (StudentMatiere m : matieres) {
                    table.addCell(new Phrase(safe(m.getMatiereNom()), normalFont));
                    table.addCell(new Phrase(String.valueOf(m.getCoefficient()), normalFont));
                    table.addCell(new Phrase(
                            m.getNote() == null ? "Non saisie" : String.valueOf(m.getNote()),
                            normalFont));
                }
            } else {
                PdfPCell emptyCell = new PdfPCell(new Phrase("Aucune matière disponible.", normalFont));
                emptyCell.setColspan(3);
                emptyCell.setHorizontalAlignment(Element.ALIGN_CENTER);
                table.addCell(emptyCell);
            }

            doc.add(table);

            Paragraph avg = new Paragraph(
                    String.format("Moyenne générale : %.2f / 20", moyenne), boldFont);
            avg.setSpacingBefore(14f);
            doc.add(avg);

            doc.close();
        } catch (Exception e) {
            throw new ServletException("Erreur lors de la génération du bulletin PDF", e);
        }
    }

    private void addHeaderCell(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(6f);
        table.addCell(cell);
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}