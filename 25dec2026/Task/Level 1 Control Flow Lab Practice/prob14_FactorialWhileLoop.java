import java.util.Scanner;

// Class to calculate factorial using while loop
class prob14_FactorialWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        // Initialize factorial and counter
        long factorial = 1;
        int counter = 1;

        // Check whether number is natural
        if (number >= 0 && number <= 20) {

            // Calculate factorial using while loop
            while (counter <= number) {

                // Multiply counter with factorial
                factorial = factorial * counter;

                // Increment counter
                counter++;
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