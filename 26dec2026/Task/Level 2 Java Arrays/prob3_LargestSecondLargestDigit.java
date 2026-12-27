import java.util.Scanner;

class LargestSecondLargestDigit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a non-negative integer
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

        // Define digit array with initial capacity of 10
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract digits and store up to 10 digits
        long tempNumber = number;

        if (tempNumber == 0) {
            digits[index] = 0;
            index++;
        }

        while (tempNumber != 0 && index < maxDigit) {
            int digit = (int) (tempNumber % 10);
            digits[index] = digit;

            tempNumber = tempNumber / 10;
            index++;
        }

        // Find largest and second-largest distinct digits
        int largest = -1;
        int secondLargest = -1;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] < largest && digits[i] > secondLargest) {
                secondLargest = digits[i];
            }
        }

        // Display results
        System.out.println("Largest Digit: " + largest);

        if (secondLargest != -1) {
            System.out.println("Second Largest Digit: " + secondLargest);
        } else {
            System.out.println("No distinct second-largest digit exists.");
        }

        input.close();
    }
}