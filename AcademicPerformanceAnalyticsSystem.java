package project1;

import java.util.*;

public class AcademicPerformanceAnalyticsSystem {

    static Scanner sc = new Scanner(System.in);
    static Map<String, Student> students = new HashMap<>();

    public static void main(String[] args) {

        int choice;
        do {
            System.out.println("\n===== Student Performance Analysis =====");
            System.out.println("1. Add Student & Marks");
            System.out.println("2. View Student Analysis");
            System.out.println("3. Overall Class Performance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudentAnalysis();
                case 3 -> overallClassPerformance();
                case 4 -> System.out.println("Program Ended");
                default -> System.out.println("Invalid Choice");
            }
        } while (choice != 4);
    }

    // Add student details and marks
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student s = new Student(id, name);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter Subject " + i + " name: ");
            String subject = sc.nextLine().toUpperCase();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            s.marks.put(subject, marks);
        }

        students.put(id, s);
        System.out.println("Student Added Successfully!");
    }

    // Individual student analysis
    static void viewStudentAnalysis() {
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        Student s = students.get(id);
        if (s == null) {
            System.out.println("Student Not Found!");
            return;
        }

        System.out.println("\n----- Student Analysis -----");
        System.out.println("ID: " + s.id);
        System.out.println("Name: " + s.name);

        int total = 0;
        for (Map.Entry<String, Integer> e : s.marks.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
            total += e.getValue();
        }

        double percentage = s.getPercentage();

        System.out.println("Total Marks: " + total);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        System.out.println("Grade: " + s.getGrade());
    }

    // Overall class performance analysis
    static void overallClassPerformance() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        double totalPercentage = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;

        for (Student s : students.values()) {
            double pct = s.getPercentage();
            totalPercentage += pct;
            if (pct > highest) highest = pct;
            if (pct < lowest) lowest = pct;
        }

        double classAverage = totalPercentage / students.size();

        System.out.println("\n----- Overall Class Performance -----");
        System.out.println("Total Students: " + students.size());
        System.out.printf("Class Average: %.2f%%\n", classAverage);
        System.out.printf("Highest Percentage: %.2f%%\n", highest);
        System.out.printf("Lowest Percentage: %.2f%%\n", lowest);
    }
}

// Student class
class Student {
    String id;
    String name;
    Map<String, Integer> marks = new HashMap<>();

    Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    double getPercentage() {
        int total = 0;
        for (int m : marks.values()) total += m;
        return marks.isEmpty() ? 0 : total / (double) marks.size();
    }

    String getGrade() {
        double p = getPercentage();
        if (p >= 90) return "A+";
        else if (p >= 80) return "A";
        else if (p >= 70) return "B";
        else if (p >= 60) return "C";
        else return "F";
    }
}
