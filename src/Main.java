public class Main {
    static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && (top == null || arr[i].getGpa() > top.getGpa())) {
                top = arr[i];
            }
        }
        return top;
    }
    static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }
    static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }
    public static void main(String[] args) {
        Student s1 = new Student("Aigerim Nurova", "S001", "Computer Science");
        Student s2 = new Student("Daniyar Omarov", "S002", "Software Engineering");
        Student s3 = new Student("Madina Sadykova", "S003", "Data Science");
        Student s4 = new Student("Timur Akhmetov", "S004", "Cybersecurity");
        Student s5 = new Student("Aruzhan Kassym", "S005", "Computer Science");
        s1.updateGPA(3.8);  s1.addCredits(60);
        s2.updateGPA(3.2);  s2.addCredits(45);
        s3.updateGPA(3.6);  s3.addCredits(72);
        s4.updateGPA(2.9);  s4.addCredits(30);
        s5.updateGPA(3.5);  s5.addCredits(54);
        s2.addCredits(10);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);
        System.out.println(s5);
        Course course = new Course("Object-Oriented Programming", "Dr. Baitulakov", 5);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 3);
        course.addStudent(s5, 4);
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent().getName());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("\n=== Error handling demo ===");
        course.addStudent(s1, 10);   // bad index
        course.addStudent(null, 0);  // null student
        try {
            s1.updateGPA(5.0);       // invalid GPA
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        Student[] arr = { s1, s2, s3, s4, s5 };
        System.out.println("\n=== Array processing ===");
        Student top = getTopStudent(arr);
        System.out.println("Top student: " + top.getName() + " (GPA " + top.getGpa() + ")");
        System.out.println("Honors students: " + countHonors(arr));
        System.out.println("Total credits: " + totalCredits(arr));
    }
}
