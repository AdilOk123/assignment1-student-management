public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;
    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[size];
    }
    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }
    public void addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: student is null.");
        } else if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range.");
        } else {
            students[index] = s;
        }
    }
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }
        return sum / count;
    }
    public Student highestCreditStudent() {
        Student best = null;
        for (Student student : students) {
            if (student != null) {                                      // пропускаем пустые места
                if (best == null || student.getCredits() > best.getCredits()) {
                    best = student;
                }
            }
        }
        return best;
    }
    public String toString() {
        int enrolled = 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                enrolled++;
                sb.append("\n  [").append(i).append("] ").append(students[i].getName());
            }
        }
        return String.format("Course{name='%s', instructor='%s', enrolled=%d/%d}%s",
                courseName, instructor, enrolled, students.length, sb);
    }
}
