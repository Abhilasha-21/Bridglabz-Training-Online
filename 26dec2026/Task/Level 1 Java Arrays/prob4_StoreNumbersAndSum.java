import java.util.Scanner;

class StoreNumbersAndSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define array and variables
        int maximumSize = 10;
        double[] numbers = new double[maximumSize];
        int index = 0;
        double total = 0.0;

        // Accept numbers until zero, negative number or maximum size
        while (true) {
            if (index == numbers.length) {
                System.out.println("Maximum limit of 10 numbers reached.");
                break;
            }

            System.out.print("Enter a number: ");

            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Enter a numeric value.");
                input.close();
                return;
            }

            double number = input.nextDouble();

            if (number <= 0) {
                break;
            }

            numbers[index] = number;
            index++;
        }

        // Display entered numbers and calculate their sum
        System.out.println("Entered Numbers:");

        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total = total + numbers[i];
        }

        // Display total
        System.out.println("Sum of Numbers: " + total);

        input.close();
    }
}