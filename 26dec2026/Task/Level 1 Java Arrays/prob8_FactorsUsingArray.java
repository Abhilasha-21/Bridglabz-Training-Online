import java.util.Scanner;

class FactorsUsingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number from user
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

        // Initialize factors array and index
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find factors and store them in the array
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {

                // Increase array capacity when it becomes full
                if (index == factors.length) {
                    int newSize = factors.length * 2;
                    int[] temp = new int[newSize];

                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }

                    factors = temp;
                }

                factors[index] = i;
                index++;
            }
        }

        // Display all factors
        System.out.println("Factors of " + number + ":");

        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }

        input.close();
    }
}