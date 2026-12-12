# Student Management System (Java + MySQL)

A practice exercise based on *La Geekipedia de Ernesto*'s intermediate Java course, built to learn how to connect a Java Swing desktop application to a MySQL database using JDBC and generate PDF reports.

## Features
* **Register, Search, Update & Delete (CRUD)** student records in a MySQL database using `PreparedStatement`.
* **Export to PDF:** Generates a formatted table report (`ReporteAlumnos.pdf`) directly on the user's Desktop using the **iText** library.
* **Desktop GUI:** Built with Java Swing (`JFrame`).

## Tech Stack
* **Language:** Java
* **GUI:** Java Swing
* **Database:** MySQL (managed locally via **XAMPP** & phpMyAdmin)
* **Libraries:**
  * `mysql-connector-java` (JDBC Driver)
  * `itextpdf` (PDF generation)

## Database Setup (XAMPP)
1. Start **Apache** and **MySQL** in the XAMPP Control Panel.
2. Open **phpMyAdmin** (`http://localhost/phpmyadmin`) and create a database named `bd_institucion`.
3. Run the following SQL query to create the `alumnos` table:

```sql
CREATE TABLE alumnos (
    id_alumno INT(11) NOT NULL AUTO_INCREMENT,
    años VARCHAR(50) NOT NULL,
    nombre VARCHAR(50) NOT NULL,
    PRIMARY KEY (id_alumno)
);
