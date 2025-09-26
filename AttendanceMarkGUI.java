import javax.swing.*;
import java.awt.GridLayout;
import java.awt.event.*;
import java.io.*;
import java.util.HashMap;

public class AttendanceMarkGUI extends JFrame {
    private JTextField deptField, yearField, sectionField;
    private JButton loadButton;
    private JPanel mainPanel;
    private java.util.List<String[]> selectedStudents;
    private java.util.Map<String, String> attendanceMap;

    public AttendanceMarkGUI() {
        super("Smart Attendance System");
        mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(0, 2, 10, 10));

        deptField = new JTextField();
        yearField = new JTextField();
        sectionField = new JTextField();
        loadButton = new JButton("Load Students");

        mainPanel.add(new JLabel("Department:"));
        mainPanel.add(deptField);
        mainPanel.add(new JLabel("Year:"));
        mainPanel.add(yearField);
        mainPanel.add(new JLabel("Section:"));
        mainPanel.add(sectionField);
        mainPanel.add(loadButton);

        add(mainPanel);

        loadButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadStudents();
            }
        });

        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void loadStudents() {
        String dept = deptField.getText();
        String year = yearField.getText();
        String section = sectionField.getText();

        selectedStudents = new java.util.ArrayList<>();
        attendanceMap = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("students.csv"))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] student = line.split(",");
                if (student[4].equalsIgnoreCase(dept) && student[2].equalsIgnoreCase(year) && student[3].equalsIgnoreCase(section)) {
                    selectedStudents.add(student);
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        if (selectedStudents.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No students found!");
        } else {
            markAttendanceGUI();
        }
    }

    private void markAttendanceGUI() {
        JFrame markFrame = new JFrame("Mark Attendance");
        markFrame.setLayout(new GridLayout(selectedStudents.size() + 1, 3, 5, 5));

        markFrame.add(new JLabel("ID"));
        markFrame.add(new JLabel("Name"));
        markFrame.add(new JLabel("Status"));

        @SuppressWarnings("unchecked")
        JComboBox<String>[] statusBoxes = new JComboBox[selectedStudents.size()];
        for (int i = 0; i < selectedStudents.size(); i++) {
            String[] s = selectedStudents.get(i);
            markFrame.add(new JLabel(s[0]));
            markFrame.add(new JLabel(s[1]));
            statusBoxes[i] = new JComboBox<>(new String[]{"Present", "Absent", "OD"});
            markFrame.add(statusBoxes[i]);
        }

        JButton saveButton = new JButton("Save Attendance");
        markFrame.add(new JLabel());
        markFrame.add(new JLabel());
        markFrame.add(saveButton);

        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                for (int i = 0; i < selectedStudents.size(); i++) {
                    attendanceMap.put(selectedStudents.get(i)[0], (String) statusBoxes[i].getSelectedItem());
                }
                JOptionPane.showMessageDialog(markFrame, "Attendance Saved!");
                markFrame.dispose();
                printAttendanceSheet();
            }
        });

        markFrame.setSize(400, selectedStudents.size() * 40);
        markFrame.setVisible(true);
    }

    private void printAttendanceSheet() {
        StringBuilder sb = new StringBuilder("--- Attendance Sheet ---\n");
        for (String[] student : selectedStudents) {
            sb.append(student[0]).append(" | ").append(student[1]).append(" | ").append(attendanceMap.get(student[0])).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }

    public static void main(String[] args) {
        new AttendanceMarkGUI();
    }
}
