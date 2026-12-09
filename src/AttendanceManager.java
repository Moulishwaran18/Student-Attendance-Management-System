import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Manages the list of students and attendance operations.
 */
public class AttendanceManager {
    private final ArrayList<Student> students;

    public AttendanceManager() {
        this.students = new ArrayList<>();
    }

    /**
     * Adds a new student if the student ID does not already exist.
     *
     * @param studentId unique student identifier
     * @param name      student full name
     * @return true if added successfully, false if duplicate ID exists
     */
    public boolean addStudent(String studentId, String name) {
        if (findStudentById(studentId) != null) {
            return false;
        }
        students.add(new Student(studentId, name));
        return true;
    }

    /**
     * Searches for a student by ID (case-insensitive).
     *
     * @param studentId the student ID to search for
     * @return the matching Student, or null if not found
     */
    public Student findStudentById(String studentId) {
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    /**
     * Marks attendance for an existing student on the given date.
     *
     * @param studentId the student ID
     * @param date      the date of attendance
     * @param status    "Present" or "Absent"
     * @return true if the student was found and attendance was marked
     */
    public boolean markAttendance(String studentId, LocalDate date, String status) {
        Student student = findStudentById(studentId);
        if (student == null) {
            return false;
        }
        student.markAttendance(date, status);
        return true;
    }
}

