import java.util.Scanner;

class NumberAnalysis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define array to store five numbers
        int totalNumbers = 5;
        int[] numbers = new int[totalNumbers];

        // Get five numbers from user
        System.out.println("Enter five numbers:");

        for (int i = 0; i < numbers.length; i++) {
            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Enter an integer.");
                input.close();
                return;
            }

            numbers[i] = input.nextInt();
        }

        // Check each number
        for (int i = 0; i < numbers.length; i++) {
            int currentNumber = numbers[i];

            if (currentNumber > 0) {
                if (currentNumber % 2 == 0) {
                    System.out.println(currentNumber + " is Positive and Even");
                } else {
                    System.out.println(currentNumber + " is Positive and Odd");
                }
            } else if (currentNumber < 0) {
                System.out.println(currentNumber + " is Negative");
            } else {
                System.out.println(currentNumber + " is Zero");
            }
        }

        // Compare first and last elements
        int firstNumber = numbers[0];
        int lastNumber = numbers[numbers.length - 1];

        if (firstNumber == lastNumber) {
            System.out.println("First and last numbers are Equal");
        } else if (firstNumber > lastNumber) {
            System.out.println("First number is Greater than last number");
        } else {
            System.out.println("First number is Less than last number");
        }

        input.close();
    }
}