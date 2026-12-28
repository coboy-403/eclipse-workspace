<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="model.User" %>

<%
    User user = (User) session.getAttribute("user");

    if (user == null || !"ADMIN".equals(user.getRole())) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    Integer totalStudents = (Integer) request.getAttribute("totalStudents");
    Integer totalEnseignants = (Integer) request.getAttribute("totalEnseignants");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    font-family: Arial, sans-serif;
    background: #f1f5f9;
}

header {
    background: #1e293b;
    color: white;
    padding: 20px 35px;
    display: flex;
    justify-content: space-between;
    align-items: center;
}

header a {
    color: white;
    text-decoration: none;
    background: #dc2626;
    padding: 10px 15px;
    border-radius: 6px;
}

.container {
    padding: 35px;
}

.stats {
    display: flex;
    gap: 20px;
    flex-wrap: wrap;
}

.card {
    background: white;
    padding: 25px;
    border-radius: 10px;
    border: 3px solid #dc2626;
    min-width: 260px;
    max-width: 350px;
    box-shadow: 0 3px 15px rgba(220, 38, 38, 0.14);
}

.card h3 {
    margin-top: 0;
    color: #64748b;
}

.number {
    font-size: 35px;
    font-weight: bold;
    color: #dc2626;
}

.actions {
    margin-top: 30px;
    display: flex;
    gap: 12px;
    flex-wrap: wrap;
}

.actions a {
    display: inline-block;
    padding: 13px 20px;
    background: #2563eb;
    color: white;
    text-decoration: none;
    border-radius: 7px;
}

.actions a:hover {
    background: #1d4ed8;
}
</style>
</head>

<body>

<header>
    <h2>Espace Administrateur</h2>
    <a href="<%= request.getContextPath() %>/logout">Déconnexion</a>
</header>

<div class="container">

    <h2>Bienvenue, <%= user.getUsername() %></h2>

    <div class="stats">
        <div class="card">
            <h3>Nombre total des étudiants</h3>
            <div class="number">
                <%= totalStudents == null ? 0 : totalStudents %>
            </div>
        </div>

        <div class="card">
            <h3>Nombre total des enseignants</h3>
            <div class="number">
                <%= totalEnseignants == null ? 0 : totalEnseignants %>
            </div>
        </div>
    </div>

    <div class="actions">
        <a href="<%= request.getContextPath() %>/students">
            Gestion des étudiants
        </a>
        <a href="<%= request.getContextPath() %>/matieres">
            Gestion des matières
        </a>
        <a href="<%= request.getContextPath() %>/admin/enseignants">
            Gestion des enseignants
        </a>
    </div>

</div>

</body>
</html>