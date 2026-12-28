
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, model.Matiere, model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null || !"ADMIN".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    List<Matiere> matieres =
        (List<Matiere>) request.getAttribute("matieres");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Gestion des matières</title>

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

input {
    padding: 10px;
    margin: 6px;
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
</style>
</head>

<body>

<header>
    <h2>Gestion des matières</h2>
</header>

<div class="container">

    <p>
        <a href="<%= request.getContextPath() %>/admin/dashboard">
            Retour au dashboard
        </a>
    </p>

    <div class="box">
        <h3>Ajouter une matière</h3>

        <form action="<%= request.getContextPath() %>/matieres"
              method="post">

            <input type="hidden" name="action" value="add">

            <input type="text" name="nom"
                   placeholder="Nom de la matière" required>

            <button type="submit">Ajouter</button>
        </form>
    </div>

    <div class="box">
        <h3>Liste des matières</h3>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Actions</th>
                </tr>
            </thead>

            <tbody>
            <% if (matieres != null && !matieres.isEmpty()) {
                for (Matiere m : matieres) { %>

                <tr>
                    <td><%= m.getId() %></td>

                    <td>
                        <form action="<%= request.getContextPath() %>/matieres"
                              method="post">

                            <input type="hidden" name="action"
                                   value="update">

                            <input type="hidden" name="id"
                                   value="<%= m.getId() %>">

                            <input type="text" name="nom"
                                   value="<%= m.getNom() %>" required>

                            <button type="submit">Modifier</button>
                        </form>
                    </td>

                    <td>
                        <form action="<%= request.getContextPath() %>/matieres"
                              method="post"
                              onsubmit="return confirm('Supprimer cette matière ?');">

                            <input type="hidden" name="action"
                                   value="delete">

                            <input type="hidden" name="id"
                                   value="<%= m.getId() %>">

                            <button type="submit" class="delete">
                                Supprimer
                            </button>
                        </form>
                    </td>
                </tr>

            <%  }
               } else { %>

                <tr>
                    <td colspan="3">Aucune matière enregistrée.</td>
                </tr>

            <% } %>
            </tbody>
        </table>
    </div>

</div>

</body>
</html>
