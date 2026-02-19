import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== STUDENT MANAGEMENT SYSTEM ===");

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();

        System.out.print("Enter Course Name: ");
        String courseName = scanner.nextLine();

        System.out.print("Enter Marks: ");
        int marks = scanner.nextInt();

        // Create objects
        Course course = new Course(courseName, marks);
        Student student = new Student(name, studentId, course);

        // Display details
        student.displayInfo();

        scanner.close();
    }
}
