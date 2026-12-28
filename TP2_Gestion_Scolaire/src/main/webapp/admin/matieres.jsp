
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, model.Matiere, model.StudentMatiere, model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null || !"ADMIN".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Integer studentId = (Integer) request.getAttribute("studentId");
    List<StudentMatiere> studentMatieres =
        (List<StudentMatiere>) request.getAttribute("studentMatieres");
    List<Matiere> allMatieres =
        (List<Matiere>) request.getAttribute("allMatieres");
    Double moyenne = (Double) request.getAttribute("moyenne");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Matières et notes</title>

<style>
* { box-sizing: border-box; }

body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: #f1f5f9;
    color: #1e293b;
}

header {
    background: #1e293b;
    color: white;
    padding: 18px 30px;
}

.container { padding: 30px; }

.box {
    background: white;
    padding: 22px;
    border-radius: 10px;
    margin-bottom: 25px;
}

input, select {
    padding: 10px;
    margin: 7px;
    border: 1px solid #cbd5e1;
    border-radius: 6px;
}

button {
    padding: 10px 15px;
    border: none;
    border-radius: 6px;
    background: #2563eb;
    color: white;
    cursor: pointer;
}

.delete { background: #dc2626; }

table {
    width: 100%;
    border-collapse: collapse;
}

th, td {
    padding: 13px;
    border-bottom: 1px solid #e2e8f0;
    text-align: left;
}

th { background: #f8fafc; }

.average {
    font-size: 22px;
    font-weight: bold;
    color: #059669;
}
</style>
</head>

<body>

<header>
    <h2>Gestion des matières et des notes</h2>
</header>

<div class="container">

    <p>
        <a href="<%= request.getContextPath() %>/students">
            Retour aux étudiants
        </a>
    </p>

    <div class="box">
        <h3>Ajouter une matière à l'étudiant #<%= studentId %></h3>

        <form action="<%= request.getContextPath() %>/student-matieres"
              method="post">

            <input type="hidden" name="action" value="add">
            <input type="hidden" name="studentId" value="<%= studentId %>">

            <select name="matiereId" required>
                <option value="">Choisir une matière</option>

                <% if (allMatieres != null) {
                    for (Matiere m : allMatieres) { %>

                    <option value="<%= m.getId() %>">
                        <%= m.getNom() %>
                    </option>

                <%  }
                   } %>
            </select>

            <input type="number" name="coefficient"
                   min="0.01" step="0.01"
                   placeholder="Coefficient" required>

            <button type="submit">Ajouter</button>
        </form>

        <p>
            Si aucune matière n'apparaît, il faut d'abord les créer
            dans la gestion des matières.
        </p>
    </div>

    <div class="box">
        <h3>Liste des matières de l'étudiant</h3>

        <table>
            <thead>
                <tr>
                    <th>Matière</th>
                    <th>Coefficient</th>
                    <th>Note / 20</th>
                    <th>Actions</th>
                </tr>
            </thead>

            <tbody>
            <% if (studentMatieres != null && !studentMatieres.isEmpty()) {
                for (StudentMatiere sm : studentMatieres) { %>

                <tr>
                    <td><%= sm.getMatiereNom() %></td>

                    <form action="<%= request.getContextPath() %>/student-matieres"
                          method="post">

                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="studentId"
                               value="<%= studentId %>">
                        <input type="hidden" name="id"
                               value="<%= sm.getId() %>">

                        <td>
                            <input type="number" name="coefficient"
                                   min="0.01" step="0.01"
                                   value="<%= sm.getCoefficient() %>" required>
                        </td>

                        <td>
                            <input type="number" name="note"
                                   min="0" max="20" step="0.01"
                                   value="<%= sm.getNote() == null
                                   ? "" : sm.getNote() %>"
                                   placeholder="Note">
                        </td>

                        <td>
                            <button type="submit">Enregistrer</button>
                    </form>

                            <form action="<%= request.getContextPath() %>/student-matieres"
                                  method="post"
                                  style="display:inline"
                                  onsubmit="return confirm('Supprimer cette matière ?');">

                                <input type="hidden" name="action"
                                       value="delete">
                                <input type="hidden" name="studentId"
                                       value="<%= studentId %>">
                                <input type="hidden" name="id"
                                       value="<%= sm.getId() %>">

                                <button type="submit" class="delete">
                                    Supprimer
                                </button>
                            </form>
                        </td>
                </tr>

            <%  }
               } else { %>

                <tr>
                    <td colspan="4">Aucune matière affectée.</td>
                </tr>

            <% } %>
            </tbody>
        </table>
    </div>

    <div class="box">
        <h3>Moyenne générale</h3>

        <div class="average">
            <%= moyenne == null ? "0.00" : String.format("%.2f", moyenne) %> / 20
        </div>
    </div>

</div>

</body>
</html>
