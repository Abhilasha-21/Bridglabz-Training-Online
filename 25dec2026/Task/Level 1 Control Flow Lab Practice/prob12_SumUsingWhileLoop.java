import java.util.Scanner;

// Class to calculate sum using while loop and formula
class prob12_SumUsingWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Initialize variables
        long sumUsingLoop = 0;
        long sumUsingFormula = 0;
        int counter = 1;

        // Check whether number is natural
        if (number >= 0) {

            // Calculate sum using while loop
            while (counter <= number) {

                // Add counter to sum
                sumUsingLoop = sumUsingLoop + counter;

                // Increment counter
                counter++;
            }

            // Calculate sum using formula
            sumUsingFormula = (long) number * (number + 1L) / 2;

            // Display both results
            System.out.println("Sum using while loop: " + sumUsingLoop);
            System.out.println("Sum using formula: " + sumUsingFormula);

            // Compare both results
            if (sumUsingLoop == sumUsingFormula) {
                System.out.println("Both computations are correct.");
            } else {
                System.out.println("Both computations are not equal.");
            }

        } else {

            // Display invalid number message
            System.out.println("The number " + number
                    + " is not a natural number.");
        }

        // Close Scanner
        input.close();
    }
}