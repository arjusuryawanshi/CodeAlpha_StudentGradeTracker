    
import java.util.ArrayList;
import java.util.Scanner;

// Student class
class Student {
    String name;
    int rollNo;
    double marks1, marks2, marks3;

    Student(String name, int rollNo,
            double marks1, double marks2, double marks3) {

        this.name = name;
        this.rollNo = rollNo;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    // Calculate average marks
    double calculateAverage() {
        return (marks1 + marks2 + marks3) / 3.0;
    }

    // Calculate grade
    String calculateGrade() {
        double avg = calculateAverage();

        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 40) return "D";
        else return "Fail";
    }
}

// Main class
public class StudentGradeTracker {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    // Add student
    static void addStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty!");
            return;
        }

        System.out.print("Enter Roll Number: ");
        int rollNo = readRollNumber();

        if (students.stream().anyMatch(s -> s.rollNo == rollNo)) {
            System.out.println("Roll number already exists!");
            return;
        }

        System.out.println("Enter marks out of 100:");

        double m1 = readMarks("Subject 1: ");
        double m2 = readMarks("Subject 2: ");
        double m3 = readMarks("Subject 3: ");

        Student s = new Student(name, rollNo, m1, m2, m3);
        students.add(s);

        System.out.println("\n Student added successfully! "); 
    }

    // Read valid roll number
    static int readRollNumber() {
        while (true) {
            try {
                int roll = Integer.parseInt(sc.nextLine());

                if (roll > 0) return roll;

                System.out.print("Enter a positive roll number: ");
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // Read marks between 0 and 100
    static double readMarks(String message) {
        while (true) {
            System.out.print(message);

            try {
                double marks = Double.parseDouble(sc.nextLine());

                if (marks >= 0 && marks <= 100) {
                    return marks;
                }

                System.out.println("Marks must be between 0 and 100!");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    // Display all student records
    static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo student records found!");
            return;
        }

        System.out.println("\n STUDENT REPORT ");

        System.out.printf("%-15s %-10s %-12s %-10s%n",
                "Name", "Roll No", "Average", "Grade");

        for (Student s : students) {
            System.out.printf("%-15s %-10d %-12.2f %-10s%n",
                    s.name, s.rollNo,
                    s.calculateAverage(), s.calculateGrade());
        }
    }

    // Calculate class summary
    static void showSummary() {

        if (students.isEmpty()) {
            System.out.println("\nNo student data available!");
            return;
        }

        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {

            double avg = s.calculateAverage();
            total += avg;

            if (avg > highest.calculateAverage()) {
                highest = s;
            }

            if (avg < lowest.calculateAverage()) {
                lowest = s;
            }
        }

        double classAverage = total / students.size();

        System.out.println("\n CLASS SUMMARY ");
        System.out.printf("Total Students: %d%n", students.size());
        System.out.printf("Class Average: %.2f%n", classAverage);

        System.out.printf("Highest Average: %.2f (%s)%n",
                highest.calculateAverage(), highest.name);

        System.out.printf("Lowest Average: %.2f (%s)%n",
                lowest.calculateAverage(), lowest.name);
    }

    // Main method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Show Class Summary");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    addStudent();
                    break;

                case "2":
                    displayStudents();
                    break;

                case "3":
                    showSummary();
                    break;

                case "4":
                    System.out.println("Thank you for using Grade Tracker!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
