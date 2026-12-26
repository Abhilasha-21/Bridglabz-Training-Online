
import java.util.Scanner;

//Program to calculate the side of a square using its perimeter.

class prob13_SquareSide {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept perimeter
        System.out.print("Enter perimeter of square: ");
        double perimeter = input.nextDouble();

        // Store number of sides
        int numberOfSides = 4;

        // Calculate side length
        double side = perimeter / numberOfSides;

        // Display the result
        System.out.println("The length of the side is " + side +
                " whose perimeter is " + perimeter);

        input.close();
    }
}
