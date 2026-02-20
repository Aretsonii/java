import java.util.Scanner;

public class Showroom {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompting user for input
        System.out.print("Enter Brand: ");
        String brand = scanner.nextLine();

        System.out.print("Enter Model: ");
        String model = scanner.nextLine();

        System.out.print("Enter Year: ");
        int year = scanner.nextInt();
        scanner.nextLine(); // Consume the leftover newline character

        System.out.print("Enter Fuel Type: ");
        String fuelType = scanner.nextLine();

        // Instantiate Car object
        Car myCar = new Car(brand, model, year, fuelType);

        // Display the details
        System.out.println("\n--- Car Details ---");
        myCar.displayDetails();

        scanner.close();
    }
}