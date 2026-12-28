<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, model.Enseignant" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des enseignants</title>
    <style>
        body { font-family: Arial, sans-serif; background: #EEF2FF; padding: 24px; }
        h1 { color: #1E1B4B; margin: 0; }
        .header-bar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 18px; }
        .btn-paie { display: inline-block; padding: 8px 14px; background: #2563EB; color: #FFFFFF; text-decoration: none; border-radius: 6px; font-weight: 600; }
        .btn-paie-sm { display: inline-block; padding: 4px 9px; background: #0F172A; color: #FFFFFF; text-decoration: none; border-radius: 5px; font-size: 13px; }
        form { background: #FFFFFF; padding: 16px; border: 1px solid #CBD5E1; margin-bottom: 20px; }
        input { padding: 8px; margin: 4px; }
        button { padding: 8px 14px; background: #4F46E5; color: #FFFFFF; border: none; cursor: pointer; }
        table { width: 100%; border-collapse: collapse; background: #FFFFFF; }
        th, td { padding: 10px 12px; border: 1px solid #CBD5E1; text-align: left; }
        th { background: #4F46E5; color: #FFFFFF; }
        tr:nth-child(even) { background: #F8FAFC; }
    </style>
</head>
<body>
    <div class="header-bar">
        <h1>Gestion des enseignants</h1>
        <a class="btn-paie" href="<%= request.getContextPath() %>/admin/paie-enseignants">Paie &amp; Heures</a>
    </div>

    <%
        Enseignant edit = (Enseignant) request.getAttribute("enseignantEdit");
    %>
    <form method="post" action="<%= request.getContextPath() %>/admin/enseignants">
        <input type="hidden" name="id" value="<%= edit != null ? edit.getId() : "" %>">
        <input type="text" name="firstname" placeholder="Prénom" required
               value="<%= edit != null ? edit.getFirstname() : "" %>">
        <input type="text" name="lastname" placeholder="Nom" required
               value="<%= edit != null ? edit.getLastname() : "" %>">
        <input type="email" name="email" placeholder="Email"
               value="<%= edit != null && edit.getEmail() != null ? edit.getEmail() : "" %>">
        <input type="text" name="specialite" placeholder="Spécialité"
               value="<%= edit != null && edit.getSpecialite() != null ? edit.getSpecialite() : "" %>">
        <button type="submit"><%= edit != null ? "Modifier" : "Ajouter" %></button>
        <% if (edit != null) { %>
            <a href="<%= request.getContextPath() %>/admin/enseignants">Annuler</a>
        <% } %>
    </form>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Prénom</th>
                <th>Nom</th>
                <th>Email</th>
                <th>Spécialité</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<Enseignant> enseignants = (List<Enseignant>) request.getAttribute("enseignants");
            if (enseignants != null && !enseignants.isEmpty()) {
                for (Enseignant e : enseignants) {
        %>
            <tr>
                <td><%= e.getId() %></td>
                <td><%= e.getFirstname() %></td>
                <td><%= e.getLastname() %></td>
                <td><%= e.getEmail() != null ? e.getEmail() : "" %></td>
                <td><%= e.getSpecialite() != null ? e.getSpecialite() : "" %></td>
                <td>
                    <a href="<%= request.getContextPath() %>/admin/enseignants?action=edit&id=<%= e.getId() %>">Modifier</a> |
                    <a href="<%= request.getContextPath() %>/admin/enseignants?action=delete&id=<%= e.getId() %>"
                       onclick="return confirm('Supprimer cet enseignant ?');">Supprimer</a> |
                    <a class="btn-paie-sm" href="<%= request.getContextPath() %>/admin/paie-enseignants?enseignantId=<%= e.getId() %>">Paie</a>
                </td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="6">Aucun enseignant trouvé.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</body>
</html>
