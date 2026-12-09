import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Helper class for reading and validating user input from the console.
 */
public class InputHelper {
    private final Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public int readMenuChoice(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(input);
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    public String readStudentId(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Student ID cannot be empty.");
            } else if (input.contains(" ")) {
                System.out.println("Student ID cannot contain spaces.");
            } else {
                return input;
            }
        }
    }

    public String readStudentName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Student name cannot be empty.");
            } else if (!input.matches("[a-zA-Z .'-]+")) {
                System.out.println("Name can only contain letters, spaces, dots, hyphens, and apostrophes.");
            } else {
                return input;
            }
        }
    }

    /**
     * Reads a date in YYYY-MM-DD format. Pressing Enter returns today's date.
     */
    public LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return LocalDate.now();
            }
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD (e.g., 2026-12-09).");
            }
        }
    }

    public String readAttendanceStatus(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("P") || input.equalsIgnoreCase("Present")) {
                return "Present";
            } else if (input.equalsIgnoreCase("A") || input.equalsIgnoreCase("Absent")) {
                return "Absent";
            } else {
                System.out.println("Invalid status. Enter 'P' for Present or 'A' for Absent.");
            }
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("Y") || input.equalsIgnoreCase("Yes")) {
                return true;
            } else if (input.equalsIgnoreCase("N") || input.equalsIgnoreCase("No")) {
                return false;
            } else {
                System.out.println("Please enter Y (Yes) or N (No).");
            }
        }
    }
}

