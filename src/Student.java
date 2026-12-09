import java.time.LocalDate;
import java.util.HashMap;

/**
 * Represents a student with an ID, name, and daily attendance records.
 */
public class Student {
    private final String studentId;
    private final String name;
    private final HashMap<LocalDate, String> attendanceRecords;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.attendanceRecords = new HashMap<>();
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public HashMap<LocalDate, String> getAttendanceRecords() {
        return attendanceRecords;
    }

    /**
     * Marks or updates attendance for a specific date.
     *
     * @param date   the attendance date
     * @param status "Present" or "Absent"
     */
    public void markAttendance(LocalDate date, String status) {
        attendanceRecords.put(date, status);
    }

    public boolean hasAttendanceOn(LocalDate date) {
        return attendanceRecords.containsKey(date);
    }

    public int getTotalClasses() {
        return attendanceRecords.size();
    }

    public int getPresentCount() {
        int presentCount = 0;
        for (String status : attendanceRecords.values()) {
            if ("Present".equalsIgnoreCase(status)) {
                presentCount++;
            }
        }
        return presentCount;
    }

    public int getAbsentCount() {
        return getTotalClasses() - getPresentCount();
    }

    /**
     * Calculates the attendance percentage based on recorded classes.
     *
     * @return attendance percentage (0.0 to 100.0), or 0.0 if no records exist
     */
    public double calculateAttendancePercentage() {
        int total = getTotalClasses();
        if (total == 0) {
            return 0.0;
        }
        return (getPresentCount() * 100.0) / total;
    }
}

