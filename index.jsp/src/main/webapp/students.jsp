<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="java.sql.Date" %>
<%@ page import="dao.Student" %>
<%@ page import="service.IService" %>
<%@ page import="service.ServiceImp" %>

<%!
    private String escapeHtml(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>

<%
    request.setCharacterEncoding("UTF-8");
    IService studentService = new ServiceImp();
    String errorMsg = null;
    String statusMsg = null;

    if ("POST".equalsIgnoreCase(request.getMethod())) {
        String action = request.getParameter("action");
        try {
            if ("add".equals(action)) {
                String firstName = request.getParameter("firstName");
                String lastName = request.getParameter("lastName");
                String dateBirth = request.getParameter("dateBirth");

                if (firstName != null && !firstName.trim().isEmpty()
                        && lastName != null && !lastName.trim().isEmpty()
                        && dateBirth != null && !dateBirth.trim().isEmpty()) {
                    Student st = new Student();
                    st.setFirstNameStudent(firstName.trim());
                    st.setLastNameStudent(lastName.trim());
                    st.setDateBirthStudent(Date.valueOf(dateBirth.trim()));
                    studentService.addStudent(st);
                    response.sendRedirect(request.getContextPath() + "/students.jsp?status=added");
                    return;
                }
            } else if ("update".equals(action)) {
                String idParam = request.getParameter("id");
                String firstName = request.getParameter("firstName");
                String lastName = request.getParameter("lastName");
                String dateBirth = request.getParameter("dateBirth");

                if (idParam != null && !idParam.trim().isEmpty()
                        && firstName != null && !firstName.trim().isEmpty()
                        && lastName != null && !lastName.trim().isEmpty()
                        && dateBirth != null && !dateBirth.trim().isEmpty()) {
                    int id = Integer.parseInt(idParam.trim());
                    Student st = new Student();
                    st.setIdStudent(id);
                    st.setFirstNameStudent(firstName.trim());
                    st.setLastNameStudent(lastName.trim());
                    st.setDateBirthStudent(Date.valueOf(dateBirth.trim()));
                    studentService.updateStudent(id, st);
                    response.sendRedirect(request.getContextPath() + "/students.jsp?status=updated");
                    return;
                }
            } else if ("delete".equals(action)) {
                String idParam = request.getParameter("id");
                if (idParam != null && !idParam.trim().isEmpty()) {
                    studentService.deleteStudent(Integer.parseInt(idParam.trim()));
                    response.sendRedirect(request.getContextPath() + "/students.jsp?status=deleted");
                    return;
                }
            }
        } catch (Exception e) {
            errorMsg = e.getMessage();
        }
    }

    String statusParam = request.getParameter("status");
    if ("added".equals(statusParam)) statusMsg = "Nayon ti estudiante.";
    else if ("updated".equals(statusParam)) statusMsg = "Nasukatan ti estudiante.";
    else if ("deleted".equals(statusParam)) statusMsg = "Naikkat ti estudiante.";

    Student studentEdit = null;
    String editIdParam = request.getParameter("editId");
    if (editIdParam != null && !editIdParam.trim().isEmpty()) {
        try {
            studentEdit = studentService.getStudentById(Integer.parseInt(editIdParam.trim()));
        } catch (Exception ignored) {
            studentEdit = null;
        }
    }

    List<Student> students = null;
    try {
        students = studentService.getAllStudent();
    } catch (Exception e) {
        errorMsg = e.getMessage();
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des étudiants</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f1f5f9;
            padding: 30px;
        }
        .container {
            max-width: 1000px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }
        h1, h2 { color: #1e293b; }
        input {
            padding: 10px;
            margin: 5px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }
        button {
            padding: 10px 18px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
        }
        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: center;
        }
        th {
            background: #1e293b;
            color: white;
        }
        a {
            text-decoration: none;
            margin: 0 6px;
        }
        .edit { color: #2563eb; }
        .delete {
            background: none;
            color: #dc2626;
            padding: 0;
            border-radius: 0;
        }
        .ok {
            color: #166534;
            background: #f0fdf4;
            padding: 10px;
            border-radius: 6px;
            margin-bottom: 12px;
        }
        .err {
            color: #b91c1c;
            background: #fef2f2;
            padding: 10px;
            border-radius: 6px;
            margin-bottom: 12px;
        }
    </style>
</head>
<body>

<div class="container">

    <h1>Gestion des étudiants</h1>

    <% if (statusMsg != null) { %>
        <div class="ok"><%= escapeHtml(statusMsg) %></div>
    <% } %>

    <% if (errorMsg != null) { %>
        <div class="err">Erreur : <%= escapeHtml(errorMsg) %></div>
    <% } %>

    <h2><%= studentEdit == null ? "Ajouter un étudiant" : "Modifier un étudiant" %></h2>

    <form action="<%= request.getContextPath() %>/students.jsp" method="post">
        <input type="hidden" name="action" value="<%= studentEdit == null ? "add" : "update" %>">
        <input type="hidden" name="id" value="<%= studentEdit != null ? studentEdit.getIdStudent() : "" %>">

        <input type="text" name="firstName" placeholder="Prénom" required
               value="<%= studentEdit != null ? escapeHtml(studentEdit.getFirstNameStudent()) : "" %>">

        <input type="text" name="lastName" placeholder="Nom" required
               value="<%= studentEdit != null ? escapeHtml(studentEdit.getLastNameStudent()) : "" %>">

        <input type="date" name="dateBirth" required
               value="<%= studentEdit != null && studentEdit.getDateBirthStudent() != null ? studentEdit.getDateBirthStudent().toString() : "" %>">

        <button type="submit">
            <%= studentEdit == null ? "Ajouter" : "Modifier" %>
        </button>

        <% if (studentEdit != null) { %>
            <a href="<%= request.getContextPath() %>/students.jsp">Annuler</a>
        <% } %>
    </form>

    <h2>Liste des étudiants</h2>

    <table>
        <tr>
            <th>ID</th>
            <th>Prénom</th>
            <th>Nom</th>
            <th>Date de naissance</th>
            <th>Actions</th>
        </tr>

        <% if (students != null && !students.isEmpty()) {
            for (Student st : students) { %>
            <tr>
                <td><%= st.getIdStudent() %></td>
                <td><%= escapeHtml(st.getFirstNameStudent()) %></td>
                <td><%= escapeHtml(st.getLastNameStudent()) %></td>
                <td><%= st.getDateBirthStudent() != null ? st.getDateBirthStudent().toString() : "" %></td>
                <td>
                    <a class="edit"
                       href="<%= request.getContextPath() %>/students.jsp?editId=<%= st.getIdStudent() %>">
                        Modifier
                    </a>

                    <form action="<%= request.getContextPath() %>/students.jsp" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= st.getIdStudent() %>">
                        <button type="submit" class="delete"
                                onclick="return confirm('Voulez-vous supprimer cet étudiant ?');">
                            Supprimer
                        </button>
                    </form>
                </td>
            </tr>
        <% } } else { %>
            <tr><td colspan="5">Aucun étudiant.</td></tr>
        <% } %>
    </table>

</div>

</body>
</html>