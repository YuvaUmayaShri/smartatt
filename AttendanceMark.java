import java.io.*;
import java.util.*;

public class AttendanceMark {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        System.out.print("Enter Year: ");
        String year = sc.nextLine();

        System.out.print("Enter Section: ");
        String section = sc.nextLine();

        List<String[]> selectedStudents = new ArrayList<>();
        Map<String, String> attendanceMap = new HashMap<>();

        // Read CSV
        try (BufferedReader br = new BufferedReader(new FileReader("students.csv"))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] student = line.split(",");
                if (student[4].equalsIgnoreCase(dept) && student[2].equalsIgnoreCase(year) && student[3].equalsIgnoreCase(section)) {
                    selectedStudents.add(student);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Mark Attendance
        for (String[] student : selectedStudents) {
            System.out.print("Enter status for " + student[1] + " (Present/Absent/OD): ");
            String status = sc.nextLine();
            attendanceMap.put(student[0], status);
        }

        // Print Attendance Sheet
        System.out.println("\n--- Attendance Sheet ---");
        for (String[] student : selectedStudents) {
            System.out.println(student[0] + " | " + student[1] + " | " + attendanceMap.get(student[0]));
        }
    }
}
