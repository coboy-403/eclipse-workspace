<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, model.Student, model.StudentMatiere, model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null || !"ETUDIANT".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Student student = (Student) request.getAttribute("student");

    List<StudentMatiere> matieres =
        (List<StudentMatiere>) request.getAttribute("matieres");

    Double moyenne = (Double) request.getAttribute("moyenne");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Espace Étudiant</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: #f1f5f9;
    color: #1e293b;
}

header {
    background: #1e293b;
    color: white;
    padding: 20px 30px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

.header-actions {
    display: flex;
    gap: 12px;
    align-items: center;
}

.btn-pdf {
    background: #0f766e;
    color: white;
    padding: 10px 15px;
    border-radius: 6px;
    text-decoration: none;
    font-weight: 600;
}

.btn-pdf:hover {
    background: #115e59;
}

.btn-logout {
    background: #dc2626;
    color: white;
    padding: 10px 15px;
    border-radius: 6px;
    text-decoration: none;
}

.btn-logout:hover {
    background: #b91c1c;
}

.container {
    padding: 30px;
}

.box {
    background: white;
    padding: 22px;
    border-radius: 10px;
    margin-bottom: 25px;
}

.box-header {
    display: flex;
    justify-content: space-between;
    align-items: center;
    gap: 12px;
    flex-wrap: wrap;
    margin-bottom: 12px;
}

.box-header h3 {
    margin: 0;
}

.info {
    display: flex;
    gap: 40px;
    flex-wrap: wrap;
}

.info p {
    color: #475569;
}

table {
    width: 100%;
    border-collapse: collapse;
}

th, td {
    padding: 14px;
    text-align: left;
    border-bottom: 1px solid #e2e8f0;
}

th {
    background: #f8fafc;
}

.average {
    font-size: 25px;
    font-weight: bold;
    color: #059669;
}

.error {
    background: #fee2e2;
    color: #b91c1c;
    padding: 15px;
    border-radius: 7px;
}
</style>
</head>

<body>

<header>
    <h2>Espace Étudiant</h2>
    <div class="header-actions">
        <% if (student != null) { %>
            <a class="btn-pdf" href="<%= request.getContextPath() %>/etudiant/bulletin.pdf">
                Télécharger bulletin (PDF)
            </a>
        <% } %>
        <a class="btn-logout" href="<%= request.getContextPath() %>/logout">
            Déconnexion
        </a>
    </div>
</header>

<div class="container">

    <h2>Bienvenue, <%= user.getUsername() %></h2>

    <% if (request.getAttribute("error") != null) { %>

        <div class="error">
            <%= request.getAttribute("error") %>
        </div>

    <% } else if (student != null) { %>

        <div class="box">
            <h3>Informations personnelles</h3>

            <div class="info">
                <p><strong>Prénom :</strong> <%= student.getFirstName() %></p>
                <p><strong>Nom :</strong> <%= student.getLastName() %></p>
                <p><strong>Date de naissance :</strong>
                    <%= student.getDateBirth() == null
                        ? "Non renseignée" : student.getDateBirth() %>
                </p>
            </div>
        </div>

        <div class="box">
            <div class="box-header">
                <h3>Mes matières et mes notes</h3>
                <a class="btn-pdf" href="<%= request.getContextPath() %>/etudiant/bulletin.pdf">
                    Télécharger mon bulletin (PDF)
                </a>
            </div>

            <table>
                <thead>
                    <tr>
                        <th>Matière</th>
                        <th>Coefficient</th>
                        <th>Note / 20</th>
                    </tr>
                </thead>

                <tbody>
                <% if (matieres != null && !matieres.isEmpty()) {
                    for (StudentMatiere sm : matieres) { %>

                    <tr>
                        <td><%= sm.getMatiereNom() %></td>
                        <td><%= sm.getCoefficient() %></td>
                        <td>
                            <%= sm.getNote() == null
                                ? "Non saisie" : sm.getNote() %>
                        </td>
                    </tr>

                <%  }
                   } else { %>

                    <tr>
                        <td colspan="3">Aucune matière disponible.</td>
                    </tr>

                <% } %>
                </tbody>
            </table>
        </div>

        <div class="box">
            <h3>Ma moyenne générale</h3>

            <div class="average">
                <%= moyenne == null ? "0.00" : String.format("%.2f", moyenne) %> / 20
            </div>
        </div>

    <% } %>

</div>

</body>
</html>