import java.util.Scanner;

class DigitFrequency {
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

        // Create array to store digits
        int[] digits = new int[count];
        tempNumber = number;

        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (tempNumber % 10);
            tempNumber = tempNumber / 10;
        }

        // Create frequency array for digits 0 to 9
        int totalDigits = 10;
        int[] frequency = new int[totalDigits];

        // Count frequency of each digit
        for (int i = 0; i < digits.length; i++) {
            int currentDigit = digits[i];
            frequency[currentDigit]++;
        }

        // Display frequency of each digit present in the number
        System.out.println("\nDigit Frequency:");

        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " = " + frequency[i]);
            }
        }

        input.close();
    }
}