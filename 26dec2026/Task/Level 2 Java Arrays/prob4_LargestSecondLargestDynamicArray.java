import java.util.Scanner;

class LargestSecondLargestDynamicArray {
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

        // Initialize digit array and its capacity
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        long tempNumber = number;

        // Handle zero separately
        if (tempNumber == 0) {
            digits[index] = 0;
            index++;
        }

        // Extract digits and expand array when necessary
        while (tempNumber != 0) {

            // Increase array capacity when it becomes full
            if (index == maxDigit) {
                maxDigit = maxDigit + 10;
                int[] temp = new int[maxDigit];

                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                digits = temp;
            }

            // Store the last digit
            int digit = (int) (tempNumber % 10);
            digits[index] = digit;
            index++;

            // Remove the last digit
            tempNumber = tempNumber / 10;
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