import java.io.*;
import java.util.*;

public class ReadCSV {
    public static void main(String[] args) {
        String line = "";
        String splitBy = ",";  // comma separated

        try (BufferedReader br = new BufferedReader(new FileReader("students.csv"))) {
            while ((line = br.readLine()) != null) {
                String[] student = line.split(splitBy);
                System.out.println("ID: " + student[0] + ", Name: " + student[1] + ", Status: " + student[2]);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
