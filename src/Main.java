import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

/**
 * Entry point for the Student Attendance Management System console application.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final InputHelper inputHelper = new InputHelper(scanner);
    private static final AttendanceManager manager = new AttendanceManager();

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   Student Attendance Management System   ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = inputHelper.readMenuChoice("Enter your choice (1-7): ", 1, 7);
            System.out.println();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    searchStudentById();
                    break;
                case 4:
                    markAttendance();
                    break;
                case 5:
                    viewAttendanceHistory();
                    break;
                case 6:
                    calculateAttendancePercentage();
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting Student Attendance Management System. Goodbye!");
                    break;
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Mark Attendance (Present / Absent)");
        System.out.println("5. View Attendance History");
        System.out.println("6. Calculate Attendance Percentage");
        System.out.println("7. Exit");
    }

    private static void addStudent() {
        System.out.println("--- Add New Student ---");
        String studentId = inputHelper.readStudentId("Enter Student ID (e.g., S101): ");

        if (manager.findStudentById(studentId) != null) {
            System.out.println("Error: A student with ID '" + studentId + "' already exists.");
            return;
        }

        String name = inputHelper.readStudentName("Enter Student Name: ");
        if (manager.addStudent(studentId, name)) {
            System.out.println("Student added successfully: " + studentId + " - " + name);
        }
    }

    private static void displayAllStudents() {
        System.out.println("--- All Registered Students ---");
        if (manager.isEmpty()) {
            System.out.println("No students found. Please add a student first.");
            return;
        }

        System.out.printf("%-12s %-25s %-12s %-12s%n", "Student ID", "Name", "Classes", "Attendance %");
        System.out.println("-----------------------------------------------------------------");
        for (Student student : manager.getAllStudents()) {
            System.out.printf("%-12s %-25s %-12d %.2f%%%n",
                    student.getStudentId(),
                    student.getName(),
                    student.getTotalClasses(),
                    student.calculateAttendancePercentage());
        }
    }

    private static void searchStudentById() {
        System.out.println("--- Search Student ---");
        if (manager.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        String studentId = inputHelper.readStudentId("Enter Student ID to search: ");
        Student student = manager.findStudentById(studentId);
        if (student == null) {
            System.out.println("No student found with ID '" + studentId + "'.");
            return;
        }

        printStudentSummary(student);
    }

    private static void markAttendance() {
        System.out.println("--- Mark Attendance ---");
        if (manager.isEmpty()) {
            System.out.println("No students registered yet. Please add a student first.");
            return;
        }

        String studentId = inputHelper.readStudentId("Enter Student ID: ");
        Student student = manager.findStudentById(studentId);
        if (student == null) {
            System.out.println("Error: No student found with ID '" + studentId + "'.");
            return;
        }

        LocalDate date = inputHelper.readDate("Enter Date (YYYY-MM-DD) or press Enter for today (" + LocalDate.now() + "): ");

        if (student.hasAttendanceOn(date)) {
            String existingStatus = student.getAttendanceRecords().get(date);
            boolean overwrite = inputHelper.readYesNo(
                    "Attendance for " + date + " is already marked as '" + existingStatus + "'. Update it? (Y/N): ");
            if (!overwrite) {
                System.out.println("Attendance update cancelled.");
                return;
            }
        }

        String status = inputHelper.readAttendanceStatus("Enter Status (P for Present / A for Absent): ");
        manager.markAttendance(studentId, date, status);
        System.out.println("Attendance marked: " + student.getName() + " (" + student.getStudentId() + ") - "
                + date + " -> " + status);
    }

    private static void viewAttendanceHistory() {
        System.out.println("--- View Attendance History ---");
        if (manager.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        String studentId = inputHelper.readStudentId("Enter Student ID: ");
        Student student = manager.findStudentById(studentId);
        if (student == null) {
            System.out.println("Error: No student found with ID '" + studentId + "'.");
            return;
        }

        System.out.println("\nStudent: " + student.getName() + " (ID: " + student.getStudentId() + ")");
        HashMap<LocalDate, String> records = student.getAttendanceRecords();
        if (records.isEmpty()) {
            System.out.println("No attendance records found for this student.");
            return;
        }

        // Sort dates chronologically for readable output
        ArrayList<LocalDate> sortedDates = new ArrayList<>(records.keySet());
        Collections.sort(sortedDates);

        System.out.printf("%-15s %-10s%n", "Date", "Status");
        System.out.println("--------------------------");
        for (LocalDate date : sortedDates) {
            System.out.printf("%-15s %-10s%n", date, records.get(date));
        }
        System.out.println("--------------------------");
        System.out.printf("Present: %d | Absent: %d | Total: %d | Percentage: %.2f%%%n",
                student.getPresentCount(),
                student.getAbsentCount(),
                student.getTotalClasses(),
                student.calculateAttendancePercentage());
    }

    private static void calculateAttendancePercentage() {
        System.out.println("--- Calculate Attendance Percentage ---");
        if (manager.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        String studentId = inputHelper.readStudentId("Enter Student ID: ");
        Student student = manager.findStudentById(studentId);
        if (student == null) {
            System.out.println("Error: No student found with ID '" + studentId + "'.");
            return;
        }

        printStudentSummary(student);
    }

    private static void printStudentSummary(Student student) {
        System.out.println("\nStudent ID   : " + student.getStudentId());
        System.out.println("Name         : " + student.getName());
        System.out.println("Total Classes: " + student.getTotalClasses());
        System.out.println("Present      : " + student.getPresentCount());
        System.out.println("Absent       : " + student.getAbsentCount());
        System.out.printf("Attendance %% : %.2f%%%n", student.calculateAttendancePercentage());
    }
}

