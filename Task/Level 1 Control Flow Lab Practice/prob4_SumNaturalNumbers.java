import java.util.Scanner;

// Class to calculate the sum of natural numbers
class prob4_SumNaturalNumbers {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Declare variables for calculation
        long sum = 0;
        long firstNumber = 1;
        long nextNumber = 1;

        // Check whether the number is natural
        if (number >= 0) {

            // Calculate sum using formula
            sum = (long) number * (number + 1L) / 2;

            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);

        } else {

            // Display message for invalid number
            System.out.println("The number " + number
                    + " is not a natural number.");
        }

        input.close();
    }
}