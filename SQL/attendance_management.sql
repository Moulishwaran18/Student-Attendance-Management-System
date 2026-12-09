-- ============================================================================
-- Student Attendance Management System - MySQL 8.0+ Implementation
-- ============================================================================
-- This standalone SQL script creates the database, tables, sample records,
-- and beginner-friendly queries for managing and analyzing student attendance.
-- ============================================================================

-- ----------------------------------------------------------------------------
-- 1. DATABASE SETUP (CREATE, USE)
-- ----------------------------------------------------------------------------

-- Create the database if it does not already exist and switch to it.
CREATE DATABASE IF NOT EXISTS student_attendance_db;
USE student_attendance_db;

-- Drop existing tables (child table first) so the script can be re-run cleanly.
DROP TABLE IF EXISTS Attendance;
DROP TABLE IF EXISTS Students;

-- ----------------------------------------------------------------------------
-- 2. TABLE CREATION (CREATE, PRIMARY KEY, FOREIGN KEY)
-- ----------------------------------------------------------------------------

-- Create the Students table to store each student's unique ID and name.
CREATE TABLE Students (
    student_id VARCHAR(20) PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL
);

-- Create the Attendance table to store daily attendance per student.
-- Uses student_id as a foreign key referencing Students(student_id).
-- A UNIQUE constraint prevents duplicate entries for the same student and date.
CREATE TABLE Attendance (
    attendance_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(20) NOT NULL,
    attendance_date DATE NOT NULL,
    status ENUM('Present', 'Absent') NOT NULL,
    CONSTRAINT fk_attendance_student
        FOREIGN KEY (student_id)
        REFERENCES Students(student_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT uq_student_date
        UNIQUE (student_id, attendance_date)
);

-- ----------------------------------------------------------------------------
-- 3. INSERT SAMPLE DATA (INSERT)
-- ----------------------------------------------------------------------------

-- Insert sample student records into the Students table.
INSERT INTO Students (student_id, student_name) VALUES
    ('S101', 'Alice Johnson'),
    ('S102', 'Bob Smith'),
    ('S103', 'Charlie Brown'),
    ('S104', 'Diana Prince'),
    ('S105', 'Ethan Hunt');

-- Insert sample attendance records across four dates into the Attendance table.
INSERT INTO Attendance (student_id, attendance_date, status) VALUES
    -- Alice Johnson (S101): 4/4 Present -> 100.00%
    ('S101', '2026-12-01', 'Present'),
    ('S101', '2026-12-02', 'Present'),
    ('S101', '2026-12-03', 'Present'),
    ('S101', '2026-12-04', 'Present'),

    -- Bob Smith (S102): 3/4 Present -> 75.00%
    ('S102', '2026-12-01', 'Present'),
    ('S102', '2026-12-02', 'Absent'),
    ('S102', '2026-12-03', 'Present'),
    ('S102', '2026-12-04', 'Present'),

    -- Charlie Brown (S103): 2/4 Present -> 50.00% (Below 75%)
    ('S103', '2026-12-01', 'Present'),
    ('S103', '2026-12-02', 'Absent'),
    ('S103', '2026-12-03', 'Absent'),
    ('S103', '2026-12-04', 'Present'),

    -- Diana Prince (S104): 3/4 Present -> 75.00%
    ('S104', '2026-12-01', 'Present'),
    ('S104', '2026-12-02', 'Present'),
    ('S104', '2026-12-03', 'Absent'),
    ('S104', '2026-12-04', 'Present'),

    -- Ethan Hunt (S105): 1/4 Present -> 25.00% (Below 75%)
    ('S105', '2026-12-01', 'Absent'),
    ('S105', '2026-12-02', 'Absent'),
    ('S105', '2026-12-03', 'Present'),
    ('S105', '2026-12-04', 'Absent');

-- ----------------------------------------------------------------------------
-- 4. CORE SELECT & REPORTING QUERIES
-- ----------------------------------------------------------------------------

-- Query 1: Display all students sorted alphabetically by student_id.
-- Demonstrates: SELECT, ORDER BY
SELECT
    student_id,
    student_name
FROM Students
ORDER BY student_id ASC;

-- Query 2: Search for a specific student by student_id.
-- Demonstrates: SELECT, WHERE
SELECT
    student_id,
    student_name
FROM Students
WHERE student_id = 'S101';

-- Query 3: Join Students and Attendance tables to view all attendance records.
-- Demonstrates: INNER JOIN, ORDER BY
SELECT
    s.student_id,
    s.student_name,
    a.attendance_date,
    a.status
FROM Students s
INNER JOIN Attendance a
    ON s.student_id = a.student_id
ORDER BY a.attendance_date ASC, s.student_id ASC;

-- Query 4: Display the complete attendance history for a specific student ('S103').
-- Demonstrates: INNER JOIN, WHERE, ORDER BY
SELECT
    s.student_id,
    s.student_name,
    a.attendance_date,
    a.status
FROM Students s
INNER JOIN Attendance a
    ON s.student_id = a.student_id
WHERE s.student_id = 'S103'
ORDER BY a.attendance_date ASC;

-- Query 5: Find all students who were Present on a specific date ('2026-12-02').
-- Demonstrates: INNER JOIN, WHERE, ORDER BY
SELECT
    s.student_id,
    s.student_name,
    a.attendance_date,
    a.status
FROM Students s
INNER JOIN Attendance a
    ON s.student_id = a.student_id
WHERE a.attendance_date = '2026-12-02'
  AND a.status = 'Present'
ORDER BY s.student_id ASC;

-- Query 6: Find all students who were Absent on a specific date ('2026-12-02').
-- Demonstrates: INNER JOIN, WHERE, ORDER BY
SELECT
    s.student_id,
    s.student_name,
    a.attendance_date,
    a.status
FROM Students s
INNER JOIN Attendance a
    ON s.student_id = a.student_id
WHERE a.attendance_date = '2026-12-02'
  AND a.status = 'Absent'
ORDER BY s.student_id ASC;

-- Query 7: Count total present and absent days for each student.
-- Uses LEFT JOIN so students with zero attendance records still appear.
-- Demonstrates: LEFT JOIN, COUNT, GROUP BY, ORDER BY
SELECT
    s.student_id,
    s.student_name,
    COUNT(a.attendance_id) AS total_classes,
    COUNT(CASE WHEN a.status = 'Present' THEN 1 END) AS total_present_days,
    COUNT(CASE WHEN a.status = 'Absent' THEN 1 END) AS total_absent_days
FROM Students s
LEFT JOIN Attendance a
    ON s.student_id = a.student_id
GROUP BY s.student_id, s.student_name
ORDER BY s.student_id ASC;

-- Query 8: Count overall Present and Absent records across the entire dataset.
-- Demonstrates: SELECT, COUNT, GROUP BY
SELECT
    status,
    COUNT(attendance_id) AS total_records
FROM Attendance
GROUP BY status;

-- Query 9: Calculate individual attendance percentage for each student.
-- AVG treats each 'Present' as 100.0 and each 'Absent' as 0.0 to compute percentage.
-- Demonstrates: LEFT JOIN, COUNT, AVG, GROUP BY, ORDER BY
SELECT
    s.student_id,
    s.student_name,
    COUNT(a.attendance_id) AS total_classes,
    COUNT(CASE WHEN a.status = 'Present' THEN 1 END) AS present_days,
    COUNT(CASE WHEN a.status = 'Absent' THEN 1 END) AS absent_days,
    COALESCE(
        ROUND(
            AVG(CASE
                    WHEN a.status = 'Present' THEN 100.0
                    WHEN a.status = 'Absent' THEN 0.0
                END),
            2
        ),
        0.00
    ) AS attendance_percentage
FROM Students s
LEFT JOIN Attendance a
    ON s.student_id = a.student_id
GROUP BY s.student_id, s.student_name
ORDER BY attendance_percentage DESC, s.student_id ASC;

-- Query 10: Display students whose attendance percentage is below 75%.
-- Demonstrates: LEFT JOIN, AVG, GROUP BY, HAVING, ORDER BY
SELECT
    s.student_id,
    s.student_name,
    COUNT(a.attendance_id) AS total_classes,
    COUNT(CASE WHEN a.status = 'Present' THEN 1 END) AS present_days,
    COALESCE(
        ROUND(
            AVG(CASE
                    WHEN a.status = 'Present' THEN 100.0
                    WHEN a.status = 'Absent' THEN 0.0
                END),
            2
        ),
        0.00
    ) AS attendance_percentage
FROM Students s
LEFT JOIN Attendance a
    ON s.student_id = a.student_id
GROUP BY s.student_id, s.student_name
HAVING attendance_percentage < 75.00
ORDER BY attendance_percentage ASC;

-- ----------------------------------------------------------------------------
-- 5. UPDATE AND DELETE EXAMPLES (UPDATE, DELETE, WHERE)
-- ----------------------------------------------------------------------------

-- Example 1 (UPDATE): Correct Ethan Hunt's (S105) attendance on 2026-12-04 from Absent to Present.
-- Demonstrates: UPDATE, WHERE
UPDATE Attendance
SET status = 'Present'
WHERE student_id = 'S105'
  AND attendance_date = '2026-12-04';

-- Verify the updated attendance record for S105 on 2026-12-04.
SELECT
    s.student_id,
    s.student_name,
    a.attendance_date,
    a.status
FROM Students s
INNER JOIN Attendance a
    ON s.student_id = a.student_id
WHERE s.student_id = 'S105'
ORDER BY a.attendance_date ASC;

-- Example 2 (DELETE): Remove a single attendance record for S105 on 2026-12-04.
-- Demonstrates: DELETE, WHERE
DELETE FROM Attendance
WHERE student_id = 'S105'
  AND attendance_date = '2026-12-04';

-- Example 3 (INSERT + DELETE): Add a temporary student and then delete them.
-- Deleting from Students also removes any child rows in Attendance via ON DELETE CASCADE.
INSERT INTO Students (student_id, student_name)
VALUES ('S999', 'Temporary Student');

DELETE FROM Students
WHERE student_id = 'S999';

