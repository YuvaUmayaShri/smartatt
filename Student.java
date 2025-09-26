public class Student {
    private int id;
    private String name;
    private String dept;
    private int year;
    private String section;

    public Student(int id, String name, String dept, int year, String section) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.year = year;
        this.section = section;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDept() { return dept; }
    public int getYear() { return year; }
    public String getSection() { return section; }
}
