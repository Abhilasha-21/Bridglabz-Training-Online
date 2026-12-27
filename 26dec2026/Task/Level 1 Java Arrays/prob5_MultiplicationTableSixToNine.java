import java.util.Scanner;

class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");

        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Enter an integer.");
            input.close();
            return;
        }

        int number = input.nextInt();

        // Define array for four multiplication results
        int startMultiplier = 6;
        int endMultiplier = 9;
        int arraySize = endMultiplier - startMultiplier + 1;

        int[] multiplicationResult = new int[arraySize];

        // Calculate and store multiplication results
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;
            multiplicationResult[i] = number * multiplier;
        }

        // Display multiplication results
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = startMultiplier + i;

            System.out.println(number + " * " + multiplier + " = "
                    + multiplicationResult[i]);
        }

        input.close();
    }
}