<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, java.util.LinkedHashMap, java.util.Map, model.Enseignant, model.PaieEnseignant" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Paie et heures des enseignants</title>
    <style>
        * { box-sizing: border-box; }
        html, body {
            margin: 0;
            padding: 0;
            min-height: 100vh;
            font-family: Arial, sans-serif;
            background: #f1f5f9;
            color: #1e293b;
        }
        .page-container {
            width: 100%;
            min-height: 100vh;
            padding: 24px 32px;
            display: flex;
            flex-direction: column;
            gap: 20px;
        }
        .topbar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            gap: 12px;
        }
        .btn-retour {
            text-decoration: none;
            padding: 8px 14px;
            background: #475569;
            color: #fff;
            border-radius: 6px;
            font-size: 14px;
        }
        form {
            background: #fff;
            padding: 16px;
            border: 1px solid #cbd5e1;
            border-radius: 8px;
            display: flex;
            flex-wrap: wrap;
            gap: 10px;
            align-items: center;
        }
        select, input, button { padding: 8px 10px; }
        button {
            background: #2563eb;
            color: #fff;
            border: none;
            border-radius: 6px;
            cursor: pointer;
        }
        .table-wrap {
            width: 100%;
            overflow-x: auto;
            background: #fff;
            border: 1px solid #cbd5e1;
            border-radius: 8px;
        }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 10px 12px; border-bottom: 1px solid #cbd5e1; text-align: left; }
        th { background: #1e293b; color: #fff; }
    </style>
</head>
<body>
    <div class="page-container">
        <div class="topbar">
            <h1 style="margin:0;">Heures effectuées et rémunération par matière</h1>
            <a class="btn-retour" href="<%= request.getContextPath() %>/admin/enseignants">Retour enseignants</a>
        </div>

        <%
            @SuppressWarnings("unchecked")
            List<Enseignant> enseignants = (List<Enseignant>) request.getAttribute("enseignants");
            @SuppressWarnings("unchecked")
            List<PaieEnseignant> details = (List<PaieEnseignant>) request.getAttribute("details");
            String selectedId = (String) request.getAttribute("selectedEnseignantId");
        %>

        <form method="post" action="<%= request.getContextPath() %>/admin/paie-enseignants">
            <select name="enseignantId" required>
                <option value="">-- Choisir un enseignant --</option>
                <% if (enseignants != null) {
                    for (Enseignant e : enseignants) {
                        String val = String.valueOf(e.getId());
                        boolean sel = val.equals(selectedId);
                %>
                    <option value="<%= e.getId() %>" <%= sel ? "selected" : "" %>>
                        <%= e.getFirstname() %> <%= e.getLastname() %>
                    </option>
                <%  }
                   } %>
            </select>

            <select name="matiereId" required>
                <option value="1">math</option>
                <option value="2">info</option>
                <option value="3">arabe</option>
                <option value="4">francais</option>
            </select>

            <input type="number" step="0.5" min="0" name="heures" placeholder="Heures" required>
            <input type="number" step="0.01" min="0" name="tarif" placeholder="Tarif /h (optionnel)">
            <button type="submit">Enregistrer</button>
        </form>

        <h2 style="margin:0;">Détail par enseignant et matière</h2>
        <div class="table-wrap">
            <table>
                <thead>
                    <tr>
                        <th>Enseignant</th>
                        <th>Matière</th>
                        <th>Heures</th>
                        <th>Tarif / h</th>
                        <th>Montant</th>
                    </tr>
                </thead>
                <tbody>
                <%
                    Map<Integer, Double> totalHeuresParProf = new LinkedHashMap<>();
                    Map<Integer, Double> totalPaieParProf = new LinkedHashMap<>();
                    Map<Integer, String> nomsProf = new LinkedHashMap<>();

                    if (details != null && !details.isEmpty()) {
                        for (PaieEnseignant p : details) {
                            int eid = p.getEnseignantId();
                            nomsProf.put(eid, p.getProfNom());
                            totalHeuresParProf.put(eid, totalHeuresParProf.getOrDefault(eid, 0.0) + p.getHeuresEffectuees());
                            totalPaieParProf.put(eid, totalPaieParProf.getOrDefault(eid, 0.0) + p.getMontantMatiere());
                %>
                    <tr>
                        <td><%= p.getProfNom() %></td>
                        <td><%= p.getMatiereNom() %></td>
                        <td><%= p.getHeuresEffectuees() %> h</td>
                        <td><%= String.format("%.2f", p.getTarifHeure()) %></td>
                        <td><%= String.format("%.2f", p.getMontantMatiere()) %></td>
                    </tr>
                <%      }
                    } else { %>
                    <tr><td colspan="5">Aucune heure enregistrée.</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>

        <h2 style="margin:0;">Récapitulatif total à payer par enseignant</h2>
        <div class="table-wrap">
            <table>
                <thead>
                    <tr>
                        <th>Enseignant</th>
                        <th>Total heures</th>
                        <th>Total à payer</th>
                    </tr>
                </thead>
                <tbody>
                <% if (!nomsProf.isEmpty()) {
                    for (Map.Entry<Integer, String> entry : nomsProf.entrySet()) {
                        int eid = entry.getKey();
                %>
                    <tr>
                        <td><%= entry.getValue() %></td>
                        <td><%= totalHeuresParProf.get(eid) %> h</td>
                        <td><%= String.format("%.2f", totalPaieParProf.get(eid)) %></td>
                    </tr>
                <%  }
                   } else { %>
                    <tr><td colspan="3">Aucun récapitulatif disponible.</td></tr>
                <% } %>
                </tbody>
            </table>
        </div>
    </div>
</body>
</html>