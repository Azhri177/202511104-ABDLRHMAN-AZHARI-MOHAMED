import java.util.Scanner;

public class Car {

    String brand;
    String model;
    int year;
    String color;

    public void getInformation(Scanner input) {

        System.out.print("Enter car brand: ");
        brand = input.nextLine();

        System.out.print("Enter car model: ");
        model = input.nextLine();

        System.out.print("Enter car year: ");
        year = Integer.parseInt(input.nextLine());

        System.out.print("Enter car color: ");
        color = input.nextLine();
    }

    public void displayInformation() {

        System.out.println("\n=== Car Specifications ===");

        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Color: " + color);
    }
}