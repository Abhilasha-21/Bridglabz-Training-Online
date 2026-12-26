import java.util.Scanner;

// Class to find greatest factor excluding the number itself
class prob9_GreatestFactorForLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Initialize greatest factor
        int greatestFactor = 1;

        // Check whether number is positive
        if (number > 0) {

            // Search for the greatest factor from number - 1
            for (int counter = number - 1; counter >= 1; counter--) {

                if (number % counter == 0) {
                    greatestFactor = counter;

                    // Stop after finding the greatest factor
                    break;
                }
            }

            System.out.println("Greatest factor of " + number
                    + " beside itself is: " + greatestFactor);

        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}