
-- ============================================
-- PROJECT: Student Fee Management Database
-- DATABASE: academy_db
-- ============================================

USE academy_db;

-- 1. Create fee_payments table
CREATE TABLE IF NOT EXISTS fee_payments (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    payment_date DATE NOT NULL,
    payment_mode VARCHAR(30) NOT NULL,
    FOREIGN KEY (student_id)
        REFERENCES students(student_id)
);

-- 2. Insert 10 payment records
-- Run this INSERT only once.
INSERT INTO fee_payments
(student_id, amount, payment_date, payment_mode)
VALUES
(1, 15000.00, '2026-12-01', 'UPI'),
(1, 15000.00, '2026-12-15', 'Cash'),
(2, 10000.00, '2026-12-02', 'Card'),
(2, 5000.00, '2026-12-16', 'UPI'),
(3, 12000.00, '2026-12-03', 'Cash'),
(3, 8000.00, '2026-12-17', 'UPI'),
(4, 20000.00, '2026-12-04', 'Card'),
(4, 10000.00, '2026-12-18', 'Cash'),
(5, 10000.00, '2026-12-05', 'UPI'),
(5, 5000.00, '2026-12-19', 'Cash');

-- 3. Display all payment records
SELECT *
FROM fee_payments
ORDER BY payment_id;

-- 4. Student fee report
SELECT
    s.student_id,
    s.full_name,
    c.course_name,
    c.course_fee,
    COALESCE(SUM(fp.amount), 0) AS total_paid,
    c.course_fee - COALESCE(SUM(fp.amount), 0)
        AS remaining_balance
FROM students s
INNER JOIN courses c
    ON s.course_id = c.course_id
LEFT JOIN fee_payments fp
    ON s.student_id = fp.student_id
GROUP BY
    s.student_id,
    s.full_name,
    c.course_name,
    c.course_fee
ORDER BY s.student_id;

-- 5. Students who have not made any payment
SELECT
    s.student_id,
    s.full_name,
    c.course_name,
    c.course_fee
FROM students s
INNER JOIN courses c
    ON s.course_id = c.course_id
LEFT JOIN fee_payments fp
    ON s.student_id = fp.student_id
WHERE fp.payment_id IS NULL;

-- 6. Total collection by payment mode
SELECT
    payment_mode,
    COUNT(payment_id) AS total_transactions,
    SUM(amount) AS total_collection
FROM fee_payments
GROUP BY payment_mode
ORDER BY total_collection DESC;

-- 7. Total collection by date
SELECT
    payment_date,
    COUNT(payment_id) AS total_transactions,
    SUM(amount) AS total_collection
FROM fee_payments
GROUP BY payment_date
ORDER BY payment_date ASC;

-- 8. Grand total collection
SELECT
    COUNT(payment_id) AS total_transactions,
    SUM(amount) AS grand_total_collection
FROM fee_payments;
