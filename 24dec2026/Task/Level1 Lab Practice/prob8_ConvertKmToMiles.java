import java.util.Scanner;

//Program to convert kilometers into miles using user input.

class prob8_ConvertKmToMiles {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept distance in kilometers
        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();

        // Store conversion factor
        double kilometersPerMile = 1.6;

        // Calculate distance in miles
        double miles = km / kilometersPerMile;

        // Display the result
        System.out.println("The total miles is " + miles +
                " mile for the given " + km + " km");

        input.close();
    }
}
