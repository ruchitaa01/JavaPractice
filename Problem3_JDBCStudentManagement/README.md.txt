# JDBC Student Management Console

## Project Overview
A Java console application that manages academy student records using JDBC and MySQL.

## Technologies Used
- Java
- MySQL 8.0
- MySQL Connector/J
- JDBC
- VS Code

## Project Structure
```text
Problem3_JDBCStudentManagement/
├── src/
│   ├── DBConnection.java
│   ├── Student.java
│   ├── StudentDAO.java
│   └── Main.java
├── lib/
│   └── MySQL Connector/J
└── README.md
```

## Features
- Add student records
- Display all students
- Search students by ID
- Update student details
- Delete student records
- Validate user input
- Handle duplicate email errors
- Handle SQL exceptions

## JDBC Concepts Practised
- JDBC Connection
- PreparedStatement
- ResultSet
- try-with-resources
- CRUD operations
- Exception handling

## Database
Database name: `academy_db`

Table: `students`

## How to Run
Compile:
```cmd
javac -cp "lib\mysql-connector-j-26.10.0\mysql-connector-j-26.10.0.jar" -d out src\DBConnection.java src\Student.java src\StudentDAO.java src\Main.java
```

Run:
```cmd
java -cp "out;lib\mysql-connector-j-26.10.0\mysql-connector-j-26.10.0.jar" Main
```

## Project Status
Completed – JDBC Student Management Practical.
