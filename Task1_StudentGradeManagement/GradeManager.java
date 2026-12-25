import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class GradeManager {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static String[] subjects = {
        "Maths", "Science", "English", "Computer"
    };

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println("   STUDENT GRADE MANAGEMENT SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Add Student");
            System.out.println("2. Record Student Marks");
            System.out.println("3. Calculate Class Average");
            System.out.println("4. Calculate Class Median");
            System.out.println("5. Generate Student Report Card");
            System.out.println("6. Display All Students");
            System.out.println("7. Exit");
            System.out.println("==================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    recordMarks();
                    break;

                case 3:
                    calculateClassAverage();
                    break;

                case 4:
                    calculateClassMedian();
                    break;

                case 5:
                    generateReport();
                    break;

                case 6:
                    displayAllStudents();
                    break;

                case 7:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }

    // Read integer safely
    static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Read marks safely
    static double readDouble(String message) {

        while (true) {
            System.out.print(message);

            try {
                double value = Double.parseDouble(sc.nextLine().trim());

                if (value >= 0 && value <= 100) {
                    return value;
                }

                System.out.println("Marks must be between 0 and 100.");

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid marks.");
            }
        }
    }

    // Find student using ID
    static Student findStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Add student
    static void addStudent() {

        System.out.println("\n--- ADD STUDENT ---");

        int id = readInt("Enter Student ID: ");

        if (findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        try {
            Student s = new Student(id, name);
            students.add(s);

            System.out.println("Student added successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // Record marks
    static void recordMarks() {

        System.out.println("\n--- RECORD MARKS ---");

        int id = readInt("Enter Student ID: ");

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        for (String subject : subjects) {

            double marks = readDouble(
                "Enter " + subject + " marks: "
            );

            s.addGrade(subject, marks);
        }

        System.out.println("Marks recorded successfully!");
    }

    // Calculate class average
    static void calculateClassAverage() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        double total = 0;
        int count = 0;

        for (Student s : students) {

            if (!s.getGrades().isEmpty()) {
                total += s.getAverageMarks();
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No marks recorded yet.");
            return;
        }

        System.out.printf(
            "Class Average: %.2f%n", total / count
        );
    }

    // Calculate class median
    static void calculateClassMedian() {

        ArrayList<Double> averages = new ArrayList<>();

        for (Student s : students) {

            if (!s.getGrades().isEmpty()) {
                averages.add(s.getAverageMarks());
            }
        }

        if (averages.isEmpty()) {
            System.out.println("No marks available.");
            return;
        }

        Collections.sort(averages);

        int n = averages.size();

        double median;

        if (n % 2 == 0) {

            median = (
                averages.get(n / 2 - 1)
                + averages.get(n / 2)
            ) / 2.0;

        } else {

            median = averages.get(n / 2);
        }

        System.out.printf("Class Median: %.2f%n", median);
    }

    // Generate individual report card
    static void generateReport() {

        int id = readInt("Enter Student ID: ");

        Student s = findStudent(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\n========== REPORT CARD ==========");

        s.displayStudent();

        System.out.println("=================================");
    }

    // Display all students in table format
    static void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("\n---------------- STUDENT RECORDS ----------------");

        System.out.printf(
            "%-10s %-20s %-12s %-12s%n",
            "ID", "NAME", "AVERAGE", "GPA"
        );

        System.out.println("-------------------------------------------------");

        for (Student s : students) {

            System.out.printf(
                "%-10d %-20s %-12.2f %-12.2f%n",
                s.getId(),
                s.getName(),
                s.getAverageMarks(),
                s.calculateGPA()
            );
        }

        System.out.println("-------------------------------------------------");
    }
}
