# Student Attendance Management System

A beginner-friendly **Student Attendance Management System** featuring a console application built with **Core Java** and a separate **MySQL 8.0+** SQL database implementation. The Java application demonstrates Object-Oriented Programming (OOP), Java Collections (`ArrayList` and `HashMap`), `LocalDate` handling, `Scanner` console input, and input validation without any external libraries or frameworks.

## Features

- **Add Student:** Register new students with a unique Student ID and full name (prevents duplicate IDs and invalid input).
- **Display All Students:** View a formatted table of all registered students, total recorded classes, and attendance percentages.
- **Search Student by ID:** Look up a student by ID (case-insensitive) to view their attendance summary.
- **Mark Attendance:** Record attendance as `Present` or `Absent` for a specific `LocalDate` (defaults to today's date if left blank, and prompts before updating an existing record).
- **View Attendance History:** Display a student's complete date-by-date attendance log sorted chronologically.
- **Calculate Attendance Percentage:** Compute and display total classes, present count, absent count, and attendance percentage for a student.

## Technologies Used

- **Core Java (JDK 21 / Java 8+ compatible)**
- `java.util.ArrayList` — stores the list of students
- `java.util.HashMap` — stores date-to-status attendance records per student
- `java.time.LocalDate` — represents attendance dates
- `java.util.Scanner` — reads user input from the console

## Project Structure

```text
Student attendance management System/
├── src/
│   ├── Student.java            # Student model with ID, name, HashMap records, and percentage calculation
│   ├── AttendanceManager.java  # Manages the ArrayList of students and attendance operations
│   ├── InputHelper.java        # Scanner wrapper for reading and validating console input
│   └── Main.java               # Console menu and application entry point
├── SQL/
│   └── attendance_management.sql  # Standalone MySQL 8.0+ database schema, sample data, and queries
└── README.md                   # Project documentation
```

## How to Compile and Run

Open a terminal in the project root directory (`Student attendance management System`).

### Windows (PowerShell / Command Prompt)

1. **Compile the Java source files:**
   ```powershell
   javac -d bin src\*.java
   ```

2. **Run the application:**
   ```powershell
   java -cp bin Main
   ```

### macOS / Linux

1. **Compile the Java source files:**
   ```bash
   javac -d bin src/*.java
   ```

2. **Run the application:**
   ```bash
   java -cp bin Main
   ```

## Sample Usage Flow

1. Choose **1** to add a student (e.g., ID: `S101`, Name: `Alice Johnson`).
2. Choose **4** to mark attendance for `S101` (press `Enter` for today's date or type `YYYY-MM-DD`, then enter `P` or `A`).
3. Choose **5** to view `S101`'s chronological attendance history.
4. Choose **6** to view `S101`'s attendance percentage.
5. Choose **2** to view all students in a summary table.
6. Choose **7** to exit.

---

## SQL Database Implementation (MySQL 8.0+)

Alongside the Core Java console application, this project includes a standalone SQL module in [SQL/attendance_management.sql](SQL/attendance_management.sql) designed for **MySQL 8.0 and above**. It operates independently and does not modify or depend on the Java source code.

### Database Schema

- **`Students` Table**
  - `student_id` (`VARCHAR(20)`, `PRIMARY KEY`) — Unique identifier for each student (e.g., `S101`)
  - `student_name` (`VARCHAR(100)`, `NOT NULL`) — Full name of the student
- **`Attendance` Table**
  - `attendance_id` (`INT AUTO_INCREMENT`, `PRIMARY KEY`) — Unique record ID
  - `student_id` (`VARCHAR(20)`, `FOREIGN KEY`) — References `Students(student_id)` with `ON DELETE CASCADE` and `ON UPDATE CASCADE`
  - `attendance_date` (`DATE`, `NOT NULL`) — Date of the class session
  - `status` (`ENUM('Present', 'Absent')`, `NOT NULL`) — Attendance status
  - `uq_student_date` (`UNIQUE (student_id, attendance_date)`) — Prevents duplicate attendance records for the same student on the same date

### Included SQL Operations & Queries

The script includes sample `INSERT` data and commented examples covering:
- **DDL & DML:** `CREATE DATABASE`, `CREATE TABLE`, `INSERT`, `SELECT`, `UPDATE`, and `DELETE`
- **Student & Attendance Lookups:** Display all students, search by `student_id`, view complete or per-student attendance history, and filter `Present` / `Absent` students using `WHERE` and `INNER JOIN` / `LEFT JOIN`
- **Aggregations & Analytics:** Count total present and absent days (`COUNT`, `GROUP BY`), calculate individual attendance percentages (`AVG`), identify students below `75%` attendance (`HAVING`), and sort results (`ORDER BY`)

### How to Run the SQL Script

#### Option 1: MySQL Command-Line Client

```bash
mysql -u your_username -p < SQL/attendance_management.sql
```

Or inside an interactive `mysql>` session:

```sql
SOURCE SQL/attendance_management.sql;
```

#### Option 2: MySQL Workbench

1. Open **MySQL Workbench** and connect to your MySQL 8.0+ server.
2. Go to **File > Open SQL Script...** and select `SQL/attendance_management.sql`.
3. Click the **Execute** (lightning bolt) icon to create the `student_attendance_db` database, populate sample records, and run all queries.

