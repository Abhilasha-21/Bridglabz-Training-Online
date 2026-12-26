
import java.util.Scanner;

//Program to calculate triangle area in square inches and centimeters.

class prob12_TriangleArea {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept base and height in inches
        System.out.print("Enter base of triangle in inches: ");
        double base = input.nextDouble();

        System.out.print("Enter height of triangle in inches: ");
        double height = input.nextDouble();

        // Store conversion values
        double centimetersPerInch = 2.54;
        double half = 0.5;

        // Calculate area in square inches
        double areaSquareInches = half * base * height;

        // Convert dimensions into centimeters
        double baseCm = base * centimetersPerInch;
        double heightCm = height * centimetersPerInch;

        // Calculate area in square centimeters
        double areaSquareCm = half * baseCm * heightCm;

        // Display the result
        System.out.println("The area of triangle is " +
                areaSquareInches + " square inches and " +
                areaSquareCm + " square centimeters");

        input.close();
    }
}
