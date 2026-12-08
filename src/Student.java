public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;
    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }
//getters
    public String getName() {
        return name;
    }
    public String getId() {
        return id;
    }
    public String getMajor() {
        return major;
    }
    public double getGpa() {
        return gpa;
    }
    public int getCredits() {
        return credits;
    }
//setters
    public void setName(String name) {
        this.name = name;
    }
    public void setId(String id) {
        this.id = id;
    }
    public void setMajor(String major) {
        this.major = major;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public void setCredits(int credits) {
        this.credits = credits;
    }
    public void addCredits(int c) {
        this.credits += c;
    }
    public void updateGPA(double newGpa) {
        setGpa(newGpa);
    }
    public boolean isHonors() {
        return gpa >= 3.5;
    }
    public String toString() {
        return "Student{name=" + name + ", id=" + id + ", major=" + major
                + ", gpa=" + gpa + ", credits=" + credits + ", honors=" + isHonors() + "}";
    }
}
