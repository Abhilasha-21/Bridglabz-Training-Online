import java.util.Scanner;

// Class to check whether a number is positive, negative, or zero
class prob6_CheckPositiveNegativeZero {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether number is positive, negative, or zero
        if (number > 0) {

            // Display positive result
            System.out.println("The number is positive.");

        } else if (number < 0) {

            // Display negative result
            System.out.println("The number is negative.");

        } else {

            // Display zero result
            System.out.println("The number is zero.");
        }

        // Close Scanner
        input.close();
    }
}