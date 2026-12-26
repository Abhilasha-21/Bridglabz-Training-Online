import java.util.Scanner;

// Program to swap two numbers

class prob7_SwapNumbers {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept first number
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        // Accept second number
        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        // Display numbers before swapping
        System.out.println("Before swapping: " +
                number1 + " and " + number2);

        // Swap numbers using a temporary variable
        int temporary = number1;
        number1 = number2;
        number2 = temporary;

        // Display swapped numbers
        System.out.println("The swapped numbers are " +
                number1 + " and " + number2);

        input.close();
    }
}
