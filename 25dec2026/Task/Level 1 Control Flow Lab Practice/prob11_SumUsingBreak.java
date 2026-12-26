import java.util.Scanner;

// Class to calculate sum using break statement
class prob11_SumUsingBreak {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Initialize total variable
        double total = 0.0;

        // Run an infinite while loop
        while (true) {

            // Get number from user
            System.out.print("Enter a number (0 or negative to stop): ");
            double enteredNumber = input.nextDouble();

            // Check whether number is zero or negative
            if (enteredNumber <= 0) {

                // Exit loop using break
                break;
            }

            // Add positive number to total
            total = total + enteredNumber;
        }

        // Display final sum
        System.out.println("The total sum is: " + total);

        // Close Scanner
        input.close();
    }
}