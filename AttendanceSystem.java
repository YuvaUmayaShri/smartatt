import java.util.*;

public class AttendanceSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read from Excel
        List<Student> studentsDB = ExcelReader.readStudents("students.xlsx");

        // Ask for Dept, Year, Section
        System.out.println("Enter Department:");
        String dept = sc.nextLine();
        System.out.println("Enter Year:");
        int year = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.println("Enter Section:");
        String section = sc.nextLine();

        // Filter based on dept, year, section
        List<StudentStatus> attendanceList = new ArrayList<>();
        for (Student s : studentsDB) {
            if (s.getDept().equalsIgnoreCase(dept) && 
                s.getYear() == year && 
                s.getSection().equalsIgnoreCase(section)) {
                attendanceList.add(new StudentStatus(s));
            }
        }

        // Mark attendance
        for (StudentStatus ss : attendanceList) {
            System.out.print("Enter status for " + ss.getStudent().getName() + " (Present/Absent/OD): ");
            String status = sc.nextLine();
            ss.markStatus(status);
        }

        // Show Final Attendance
        System.out.println("\n--- Attendance Sheet ---");
        for (StudentStatus ss : attendanceList) {
            ss.showStatus();
        }

        sc.close();
    }
}
