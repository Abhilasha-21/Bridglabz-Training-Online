
import java.util.Scanner;

//Program to convert distance in feet into yards and miles.

class prob14_FeetToYardsMiles {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept distance in feet
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        // Store conversion values
        int feetPerYard = 3;
        int yardsPerMile = 1760;

        // Convert feet into yards
        double distanceInYards = distanceInFeet / feetPerYard;

        // Convert yards into miles
        double distanceInMiles = distanceInYards / yardsPerMile;

        // Display the result
        System.out.println("The distance in feet is " + distanceInFeet +
                ", in yards is " + distanceInYards +
                " and in miles is " + distanceInMiles);

        input.close();
    }
}
