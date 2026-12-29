# Student Fee Management Database

## Project Overview
A MySQL-based project designed to manage student fee payments, course fees and installment records.

## Technologies Used
- MySQL
- MySQL Workbench
- SQL

## Database Tables

### 1. Students
Stores student information.

### 2. Courses
Stores course names and course fees.

### 3. Fee Payments
Stores payment details:
- payment_id (Primary Key)
- student_id (Foreign Key)
- amount
- payment_date
- payment_mode

## Features
- Create fee payment records.
- Maintain installment payments.
- Calculate total fees paid by each student.
- Calculate remaining fee balance.
- Identify students who have not made payments.
- Calculate total collection by payment mode.
- Calculate total collection by date.
- Count payment transactions.

## SQL Concepts Practised
- CREATE TABLE
- INSERT INTO
- INNER JOIN
- LEFT JOIN
- SUM()
- COUNT()
- GROUP BY
- ORDER BY
- COALESCE()
- Primary Key and Foreign Key

## Sample Data
- 6 students
- 3 courses
- 10 payment transactions

## Project Status
Completed – Student Fee Management SQL Practical.