import java.util.Scanner;

// Class to find greatest factor using while loop
class prob10_GreatestFactorWhileLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Initialize greatest factor
        int greatestFactor = 1;

        // Check whether number is positive
        if (number > 0) {

            int counter = number - 1;

            // Search for greatest factor using while loop
            while (counter >= 1) {

                if (number % counter == 0) {
                    greatestFactor = counter;

                    // Stop after finding the greatest factor
                    break;
                }

                counter--;
            }

            System.out.println("Greatest factor of " + number
                    + " beside itself is: " + greatestFactor);

        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}