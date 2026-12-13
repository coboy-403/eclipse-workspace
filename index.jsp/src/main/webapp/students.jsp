<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, dao.Student" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des Étudiants</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        form { margin-bottom: 25px; }
        input { padding: 6px; margin-right: 8px; }
        button { padding: 6px 14px; cursor: pointer; }
        table { border-collapse: collapse; width: 75%; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: left; }
        th { background-color: #f4f4f4; }
        a { margin-right: 10px; text-decoration: none; }
    </style>
</head>
<body>

    <%
        Student stEdit = (Student) request.getAttribute("studentEdit");
        boolean isEdit = (stEdit != null);
    %>

    <h2><%= isEdit ? "Modifier l'Étudiant" : "Ajouter un Étudiant" %></h2>
    <form action="students" method="post">
        <% if (isEdit) { %>
            <input type="hidden" name="id" value="<%= stEdit.getIdStudent() %>">
        <% } %>
        <input type="text" name="firstName" placeholder="Prénom" value="<%= isEdit ? stEdit.getFirstNameStudent() : "" %>" required>
        <input type="text" name="lastName" placeholder="Nom" value="<%= isEdit ? stEdit.getLastNameStudent() : "" %>" required>
        <input type="date" name="dateBirth" value="<%= isEdit ? stEdit.getDateBirthStudent() : "" %>" required>
        <button type="submit"><%= isEdit ? "Enregistrer" : "Ajouter" %></button>
        <% if (isEdit) { %>
            <a href="students">Annuler</a>
        <% } %>
    </form>

    <h2>Liste des Étudiants</h2>
    <table>
        <tr>
            <th>ID</th>
            <th>Prénom</th>
            <th>Nom</th>
            <th>Date de naissance</th>
            <th>Actions</th>
        </tr>
        <%
            List<Student> students = (List<Student>) request.getAttribute("students");
            if (students != null) {
                for (Student s : students) {
        %>
        <tr>
            <td><%= s.getIdStudent() %></td>
            <td><%= s.getFirstNameStudent() %></td>
            <td><%= s.getLastNameStudent() %></td>
            <td><%= s.getDateBirthStudent() %></td>
            <td>
                <a href="students?action=edit&id=<%= s.getIdStudent() %>">Modifier</a>
                <a href="students?action=delete&id=<%= s.getIdStudent() %>" onclick="return confirm('Supprimer cet étudiant ?');">Supprimer</a>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>

</body>
</html>