import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Prompting the user
        System.out.print("Enter Student ID: ");
        String id = input.nextLine();

        System.out.print("Enter Full Name: ");
        String name = input.nextLine();

        System.out.print("Enter Course Name: ");
        String course = input.nextLine();

        // Instantiate the StudentRecord object
        StudentRecord student = new StudentRecord(id, name, course);

        // Call the method to display details
        student.displayInfo();

        // Close the scanner to free up resources
        input.close();
    }
}