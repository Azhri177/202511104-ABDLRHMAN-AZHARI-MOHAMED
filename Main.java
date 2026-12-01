import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Car car = new Car();

        System.out.println("=== AI Car Detection System ===");

        System.out.print("Enter vehicle type: ");
        String type = input.nextLine();

        if (type.equalsIgnoreCase("car")) {

            System.out.println("\nCar Detected!");

            car.getInformation(input);
            car.displayInformation();

        } else {
            System.out.println("\nNo Car Detected!");
        }

        input.close();
    }
}