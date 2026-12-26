import java.util.Scanner;

// Class to calculate the sum until the user enters zero
class prob10_SumUntilZero {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Initialize total and user input variables
        double total = 0.0;
        double enteredNumber;

        // Get the first number from user
        System.out.print("Enter a number (0 to stop): ");
        enteredNumber = input.nextDouble();

        // Continue adding numbers until zero is entered
        while (enteredNumber != 0) {

            // Add entered number to total
            total = total + enteredNumber;

            // Get the next number from user
            System.out.print("Enter another number (0 to stop): ");
            enteredNumber = input.nextDouble();
        }

        // Display final sum
        System.out.println("The total sum is: " + total);

        // Close Scanner
        input.close();
    }
}