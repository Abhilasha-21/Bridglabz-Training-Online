import java.util.Scanner;

// Class to calculate power using for loop
class prob12_PowerUsingForLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get base number and power from user
        System.out.print("Enter the base number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Initialize result
        long result = 1;

        // Check whether inputs are non-negative
        if (number >= 0 && power >= 0) {

            // Calculate power using for loop
            for (int counter = 1; counter <= power; counter++) {
                result = result * number;
            }

            System.out.println(number + " raised to power "
                    + power + " is: " + result);

        } else {
            System.out.println("Please enter non-negative integers.");
        }

        input.close();
    }
}