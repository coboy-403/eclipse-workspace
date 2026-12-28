# eclipse-workspace

This repository contains Java web development projects from an Eclipse workspace.

## Projects

- **`index.jsp`** — a student management web application organized into DAO, service, and servlet layers, with a JSP interface.
- **`testJEE`** — a smaller Java/JDBC practice project containing student and DAO classes.

- **TP2_Gestion_Scolaire** — a school management application with student, teacher, subject and bulletin features.

## Technology

- Java 17
- JSP and Java Servlets
- Apache Tomcat 9 (for `index.jsp`)
- MySQL Connector/J 8.0.33 (included in `index.jsp` under `WEB-INF/lib`)

## Open in Eclipse

Import the projects from this repository using **File → Import → Existing Projects into Workspace**, then select `index.jsp` and/or `testJEE`.

Both projects connect to a local MySQL database through their DAO classes. Review and configure those connection settings and the database schema for your own environment before running the applications.

## Repository contents

Eclipse workspace metadata, the local Tomcat server configuration, and generated Java build output are excluded. The repository contains the project source files and the MySQL connector bundled with `index.jsp`.
