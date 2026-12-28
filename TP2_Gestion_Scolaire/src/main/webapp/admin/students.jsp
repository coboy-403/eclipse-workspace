
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, model.Student, model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null || !"ADMIN".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Student> students =
        (List<Student>) request.getAttribute("students");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Gestion des étudiants</title>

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
    padding: 18px 30px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

header a {
    color: white;
    text-decoration: none;
    background: #dc2626;
    padding: 10px 14px;
    border-radius: 6px;
}

.container {
    padding: 30px;
}

.form-box, .table-box {
    background: white;
    padding: 22px;
    border-radius: 10px;
    margin-bottom: 25px;
}

input {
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

table {
    width: 100%;
    border-collapse: collapse;
}

th, td {
    padding: 13px;
    border-bottom: 1px solid #e2e8f0;
    text-align: left;
}

th {
    background: #f8fafc;
}

.delete {
    background: #dc2626;
}

.subjects {
    display: inline-block;
    background: #059669;
    color: white;
    padding: 8px 12px;
    border-radius: 5px;
    text-decoration: none;
    margin: 3px;
}

.bulletin {
    display: inline-block;
    background: #dc2626;
    color: white;
    padding: 8px 12px;
    border-radius: 5px;
    text-decoration: none;
    margin: 3px;
}

.actions {
    display: flex;
    flex-wrap: wrap;
    gap: 5px;
    align-items: center;
}

.back {
    color: #2563eb;
    text-decoration: none;
}
</style>
</head>

<body>

<header>
    <h2>Gestion des étudiants</h2>

    <a href="<%= request.getContextPath() %>/logout">
        Déconnexion
    </a>
</header>

<div class="container">

    <p>
        <a class="back"
           href="<%= request.getContextPath() %>/admin/dashboard">
            Retour au dashboard
        </a>
    </p>

    <!-- Ajouter un étudiant -->
    <div class="form-box">

        <h3>Ajouter un étudiant</h3>

        <form action="<%= request.getContextPath() %>/students"
              method="post">

            <input type="hidden" name="action" value="add">

            <input type="text"
                   name="firstName"
                   placeholder="Prénom"
                   required>

            <input type="text"
                   name="lastName"
                   placeholder="Nom"
                   required>

            <input type="date" name="dateBirth">

            <button type="submit">Ajouter</button>

        </form>

    </div>

    <!-- Liste des étudiants -->
    <div class="table-box">

        <h3>Liste des étudiants</h3>

        <table>

            <thead>
                <tr>
                    <th>ID</th>
                    <th>Prénom</th>
                    <th>Nom</th>
                    <th>Date de naissance</th>
                    <th>Matières</th>
                    <th>Actions</th>
                </tr>
            </thead>

            <tbody>

            <%
                if (students != null && !students.isEmpty()) {

                    for (Student s : students) {

                        String formId = "update-" + s.getId();
            %>

                <tr>

                    <td>
                        <%= s.getId() %>

                        <form id="<%= formId %>"
                              action="<%= request.getContextPath() %>/students"
                              method="post">

                            <input type="hidden"
                                   name="action"
                                   value="update">

                            <input type="hidden"
                                   name="id"
                                   value="<%= s.getId() %>">

                        </form>
                    </td>

                    <td>
                        <input type="text"
                               name="firstName"
                               form="<%= formId %>"
                               value="<%= s.getFirstName() %>"
                               required>
                    </td>

                    <td>
                        <input type="text"
                               name="lastName"
                               form="<%= formId %>"
                               value="<%= s.getLastName() %>"
                               required>
                    </td>

                    <td>
                        <input type="date"
                               name="dateBirth"
                               form="<%= formId %>"
                               value="<%= s.getDateBirth() == null
                                   ? "" : s.getDateBirth() %>">
                    </td>

                    <td>
                        <a class="subjects"
                           href="<%= request.getContextPath() %>/student-matieres?studentId=<%= s.getId() %>">
                            Matières
                        </a>

                        <a class="bulletin"
                           href="<%= request.getContextPath() %>/bulletin?studentId=<%= s.getId() %>">
                            Bulletin PDF
                        </a>
                    </td>

                    <td>
                        <div class="actions">

                            <button type="submit"
                                    form="<%= formId %>">
                                Modifier
                            </button>

                            <form action="<%= request.getContextPath() %>/students"
                                  method="post"
                                  onsubmit="return confirm('Supprimer cet étudiant ?');">

                                <input type="hidden"
                                       name="action"
                                       value="delete">

                                <input type="hidden"
                                       name="id"
                                       value="<%= s.getId() %>">

                                <button type="submit" class="delete">
                                    Supprimer
                                </button>

                            </form>

                        </div>
                    </td>

                </tr>

            <%
                    }

                } else {
            %>

                <tr>
                    <td colspan="6">
                        Aucun étudiant enregistré.
                    </td>
                </tr>

            <%
                }
            %>

            </tbody>

        </table>

    </div>

</div>

</body>
</html>
