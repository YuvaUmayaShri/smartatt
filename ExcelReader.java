import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    public static List<Student> readStudents(String filePath) {
        List<Student> students = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);

            // Skip header row (start from row 1)
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);

                if (row == null) continue;

                int id = (int) row.getCell(0).getNumericCellValue();
                String name = row.getCell(1).getStringCellValue();
                String dept = row.getCell(2).getStringCellValue();
                int year = (int) row.getCell(3).getNumericCellValue();
                String section = row.getCell(4).getStringCellValue();

                students.add(new Student(id, name, dept, year, section));
            }

        } catch (IOException e) {
            System.out.println("Error reading Excel: " + e.getMessage());
        }

        return students;
    }
}
