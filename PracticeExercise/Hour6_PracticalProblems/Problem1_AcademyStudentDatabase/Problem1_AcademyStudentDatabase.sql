
-- ============================================
-- PROJECT: Academy Student Database
-- DATABASE: academy_db
-- DESCRIPTION: Student and course management
-- ============================================

-- 1. Create and select database
CREATE DATABASE IF NOT EXISTS academy_db;
USE academy_db;

-- 2. Create courses table
CREATE TABLE IF NOT EXISTS courses (
    course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    course_fee DECIMAL(10,2) NOT NULL
);

-- 3. Create students table
CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    age INT,
    course_id INT NOT NULL,
    FOREIGN KEY (course_id)
        REFERENCES courses(course_id)
);

-- 4. Insert course records
INSERT INTO courses (course_name, course_fee)
VALUES
('Java Programming', 30000.00),
('Python Programming', 25000.00),
('Web Development', 35000.00);

-- 5. Insert student records
INSERT INTO students (full_name, email, age, course_id)
VALUES
('Rahul Sharma', 'rahul@gmail.com', 21, 1),
('Priya Patel', 'priya@gmail.com', 22, 2),
('Amit Kumar', 'amit@gmail.com', 20, 1),
('Sneha Singh', 'sneha@gmail.com', 23, 3),
('Rohan Mehta', 'rohan@gmail.com', 24, 2),
('Neha Verma', 'neha@gmail.com', 19, 3);

-- 6. Display all students
SELECT * FROM students;

SELECT * FROM students
WHERE email = 'rahul@gmail.com';

SELECT
    s.student_id,
    s.full_name,
    s.email,
    c.course_name
FROM students s
INNER JOIN courses c
ON s.course_id = c.course_id;

SELECT
    s.student_id,
    s.full_name,
    c.course_name
FROM students s
INNER JOIN courses c
ON s.course_id = c.course_id
WHERE c.course_name = 'Java Programming';

SELECT * FROM students
ORDER BY age ASC;

SELECT
    c.course_name,
    COUNT(s.student_id) AS total_students
FROM courses c
LEFT JOIN students s
ON c.course_id = s.course_id
GROUP BY c.course_id, c.course_name;
SHOW TABLES;
SELECT * FROM courses;
SELECT * FROM students;
