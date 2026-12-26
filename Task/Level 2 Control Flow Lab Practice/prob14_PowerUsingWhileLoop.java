import java.util.Scanner;

// Class to calculate power using while loop
class prob14_PowerUsingWhileLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get base number and power from user
        System.out.print("Enter the base number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Initialize result and counter
        long result = 1;
        int counter = 0;

        // Check whether inputs are non-negative
        if (number >= 0 && power >= 0) {

            // Calculate power using while loop
            while (counter < power) {
                result = result * number;
                counter++;
            }

            System.out.println(number + " raised to power "
                    + power + " is: " + result);

        } else {
            System.out.println("Please enter non-negative integers.");
        }

        input.close();
    }
}