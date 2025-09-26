public class StudentStatus {
    private Student student;
    private String status; // Present / Absent / OD

    public StudentStatus(Student student) {
        this.student = student;
        this.status = "Absent"; // default
    }

    public void markStatus(String status) {
        this.status = status;
    }

    public void showStatus() {
        System.out.println(student.getId() + " | " + student.getName() + " | " + status);
    }

    // Getter for Student
    public Student getStudent() {
        return student;
    }
}
