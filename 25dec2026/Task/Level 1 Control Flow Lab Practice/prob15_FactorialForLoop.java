import java.util.Scanner;

// Class to calculate factorial using for loop
class prob15_FactorialForLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        // Initialize factorial variable
        long factorial = 1;

        // Check whether number is natural and within supported range
        if (number >= 0 && number <= 20) {

            // Calculate factorial using for loop
            for (int counter = 1; counter <= number; counter++) {

                // Multiply counter with factorial
                factorial = factorial * counter;
            }

            // Display factorial
            System.out.println("Factorial of " + number
                    + " is: " + factorial);

        } else if (number > 20) {

            // Display message for values exceeding long capacity
            System.out.println("Enter a number between 0 and 20.");

        } else {

            // Display invalid number message
            System.out.println("The number is not a natural number.");
        }

        // Close Scanner
        input.close();
    }
}