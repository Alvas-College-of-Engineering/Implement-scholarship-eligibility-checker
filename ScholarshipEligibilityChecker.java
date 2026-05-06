import java.util.Scanner;

// Student class
class Student {
    String name;
    double marks;
    double attendance;
    double income;

    // Constructor
    Student(String name, double marks, double attendance, double income) {
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
        this.income = income;
    }

    // Method to check eligibility
    boolean isEligible() {
        if (marks >= 75 && attendance >= 80 && income <= 300000) {
            return true;
        }
        return false;
    }

    // Method to display result
    void displayResult() {
        System.out.println("\n--- Scholarship Eligibility Result ---");
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Attendance: " + attendance + "%");
        System.out.println("Family Income: " + income);

        if (isEligible()) {
            System.out.println("Status: Eligible for Scholarship ✅");
        } else {
            System.out.println("Status: Not Eligible ❌");
        }
    }
}

// Main class
public class ScholarshipEligibilityChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (%): ");
        double marks = sc.nextDouble();

        System.out.print("Enter Attendance (%): ");
        double attendance = sc.nextDouble();

        System.out.print("Enter Family Income: ");
        double income = sc.nextDouble();

        // Create object
        Student student = new Student(name, marks, attendance, income);

        // Display result
        student.displayResult();

        sc.close();
    }
}