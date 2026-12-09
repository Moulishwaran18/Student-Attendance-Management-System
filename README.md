# Student Attendance Management System

A beginner-friendly console-based **Student Attendance Management System** built using **Core Java**. It demonstrates Object-Oriented Programming (OOP), Java Collections (`ArrayList` and `HashMap`), `LocalDate` handling, `Scanner` console input, and input validation without any external libraries or frameworks.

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

