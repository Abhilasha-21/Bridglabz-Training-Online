import java.util.Scanner;

class FizzBuzzArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get a positive integer from user
        System.out.print("Enter a positive integer: ");

        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Enter an integer.");
            input.close();
            return;
        }

        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid number. Enter a positive integer.");
            input.close();
            return;
        }

        // Create String array to store FizzBuzz results
        String[] results = new String[number];

        int fizzDivisor = 3;
        int buzzDivisor = 5;

        // Generate and store FizzBuzz results
        for (int i = 0; i < results.length; i++) {
            int currentNumber = i + 1;

            if (currentNumber % fizzDivisor == 0
                    && currentNumber % buzzDivisor == 0) {
                results[i] = "FizzBuzz";
            } else if (currentNumber % fizzDivisor == 0) {
                results[i] = "Fizz";
            } else if (currentNumber % buzzDivisor == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = String.valueOf(currentNumber);
            }
        }

        // Display results with their positions
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + (i + 1) + " = " + results[i]);
        }

        input.close();
    }
}