# Academy Student Database

## Project Overview
The Academy Student Database is a MySQL-based project developed to manage student information and course details efficiently.

## Technologies Used
- MySQL
- MySQL Workbench
- SQL

## Database Structure

### 1. Courses Table
Stores course information:
- course_id (Primary Key)
- course_name
- course_fee

### 2. Students Table
Stores student information:
- student_id (Primary Key)
- full_name
- email (Unique)
- age
- course_id (Foreign Key)

## Features
- Create and manage student and course tables.
- Insert student and course records.
- Search students using email.
- Display students with their course names using INNER JOIN.
- Filter students by course.
- Sort students by age.
- Count students enrolled in each course using LEFT JOIN and GROUP BY.
- Enforce UNIQUE and FOREIGN KEY constraints.

## SQL Concepts Practised
- CREATE DATABASE and CREATE TABLE
- INSERT INTO and SELECT
- WHERE and ORDER BY
- INNER JOIN and LEFT JOIN
- COUNT() and GROUP BY
- PRIMARY KEY and FOREIGN KEY
- UNIQUE constraints

## How to Run
1. Open MySQL Workbench.
2. Open `Problem1_AcademyStudentDatabase.sql`.
3. Execute the script in a fresh database named `academy_db`.
4. Run the SELECT queries to view the results.

**Note:** The SQL script is intended for initial setup. If the database already contains the sample records, don't execute the INSERT statements again.

## Sample Data
- 3 courses
- 6 students

## Project Status
Completed – Academic SQL Practical Project.