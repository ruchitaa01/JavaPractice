
# Problem 4 - JDBC Fee Collection Report

## Project Overview
A Java console application that generates fee collection reports for an academy using JDBC and MySQL.

## Technologies Used
- Java
- MySQL
- JDBC
- MySQL Connector/J

## Database
Database name: academy_db

Existing tables used:
- students
- courses
- fee_payments

## Project Structure
```text
Problem4_JDBCFeeCollectionReport/
├── src/
│   ├── DBConnection.java
│   ├── FeeReportDAO.java
│   └── Main.java
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── out/
├── screenshots/
└── README.md
```

## Features
1. Display student-wise fee reports.
2. Calculate total amount paid by each student.
3. Calculate outstanding fee balances.
4. Search fee reports using student ID.
5. Display total collection grouped by payment mode.
6. Include students who have made zero payments.
7. Display aligned console reports using printf.
8. Handle invalid student IDs and SQL exceptions.

## JDBC Concepts Used
- Database connectivity using DriverManager.
- PreparedStatement.
- ResultSet.
- INNER JOIN and LEFT JOIN.
- SUM and COALESCE.
- GROUP BY and ORDER BY.
- Try-with-resources.
- Exception handling.

## Compile and Run

Compile:
```cmd
javac -cp "lib\mysql-connector-j-26.10.0\mysql-connector-j-26.10.0.jar" -d out src\DBConnection.java src\FeeReportDAO.java src\Main.java
```

Run:
```cmd
java -cp "out;lib\mysql-connector-j-26.10.0\mysql-connector-j-26.10.0.jar" Main
```

## Menu Options
1. Student-wise Fee Report
2. Search Fee Report by Student ID
3. Collection by Payment Mode
4. Exit

## Expected Submission
- Java source code.
- Sample console output screenshots for both reports and student search.
- README documentation.

## Status
Completed and tested.
