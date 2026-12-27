import java.util.Scanner;

class ReverseNumberUsingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a non-negative number
        System.out.print("Enter a non-negative number: ");

        if (!input.hasNextLong()) {
            System.err.println("Invalid input. Enter a whole number.");
            input.close();
            return;
        }

        long number = input.nextLong();

        if (number < 0) {
            System.err.println("Negative numbers are not allowed.");
            input.close();
            return;
        }

        // Find the number of digits
        long tempNumber = number;
        int count = 0;

        if (tempNumber == 0) {
            count = 1;
        } else {
            while (tempNumber != 0) {
                count++;
                tempNumber = tempNumber / 10;
            }
        }

        // Store digits in an array
        int[] digits = new int[count];
        tempNumber = number;

        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (tempNumber % 10);
            tempNumber = tempNumber / 10;
        }

        // Create another array to store digits in reverse order
        int[] reversedDigits = new int[digits.length];

        for (int i = 0; i < digits.length; i++) {
            reversedDigits[i] = digits[digits.length - 1 - i];
        }

        // Display digits in reverse order
        System.out.print("Digits in Reverse Order: ");

        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }

        System.out.println();

        input.close();
    }
}