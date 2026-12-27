import java.util.Scanner;

class MultiplicationTableArray {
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

        // Define multiplication table array
        int tableSize = 10;
        int[] multiplicationTable = new int[tableSize];

        // Calculate and store multiplication results
        for (int i = 0; i < multiplicationTable.length; i++) {
            int multiplier = i + 1;
            multiplicationTable[i] = number * multiplier;
        }

        // Display multiplication table
        for (int i = 0; i < multiplicationTable.length; i++) {
            int multiplier = i + 1;

            System.out.println(number + " * " + multiplier + " = "
                    + multiplicationTable[i]);
        }

        input.close();
    }
}