
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;

public class Student {

    // Private attributes (Encapsulation)
    private int id;
    private String name;
    private Map<String, Double> grades;

    // Constructor
    public Student(int id, String name) {
        setId(id);
        setName(name);
        grades = new HashMap<>();
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Setter for ID
    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException(
                "Student ID must be positive."
            );
        }
        this.id = id;
    }

    // Getter for Name
    public String getName() {
        return name;
    }

    // Setter for Name
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Student name cannot be empty."
            );
        }
        this.name = name.trim();
    }

    // Add or update subject marks
    public void addGrade(String subject, double marks) {
        if (subject == null || subject.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Subject name cannot be empty."
            );
        }

        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100."
            );
        }

        grades.put(subject.trim(), marks);
    }

    // Get all subject marks
    public Map<String, Double> getGrades() {
        return Collections.unmodifiableMap(grades);
    }

    // Calculate total marks
    public double getTotalMarks() {
        double total = 0;

        for (double marks : grades.values()) {
            total += marks;
        }

        return total;
    }

    // Calculate average marks
    public double getAverageMarks() {
        if (grades.isEmpty()) {
            return 0;
        }

        return getTotalMarks() / grades.size();
    }

    // Calculate GPA (provisional 10-point scale)
    public double calculateGPA() {
        return getAverageMarks() / 10.0;
    }

    // Display student details
    public void displayStudent() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Subject Marks: " + grades);
        System.out.printf("Total Marks: %.2f%n", getTotalMarks());
        System.out.printf("Average Marks: %.2f%n", getAverageMarks());
        System.out.printf("GPA: %.2f / 10%n", calculateGPA());
    }
}
