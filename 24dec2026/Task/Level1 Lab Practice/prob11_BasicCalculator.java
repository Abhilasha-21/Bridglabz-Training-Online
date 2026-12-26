
import java.util.Scanner;

//Program to perform basic arithmetic operations.

class prob11_BasicCalculator {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept two numbers
        System.out.print("Enter first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double number2 = input.nextDouble();

        // Perform arithmetic operations
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;

        // Check denominator before division
        if (number2 != 0) {

            double division = number1 / number2;

            // Display all results
            System.out.println("The addition, subtraction, multiplication " +
                    "and division values of 2 numbers " +
                    number1 + " and " + number2 + " are " +
                    addition + ", " + subtraction + ", " +
                    multiplication + ", and " + division);

        } else {

            // Display results when division is not possible
            System.out.println("Addition: " + addition);
            System.out.println("Subtraction: " + subtraction);
            System.out.println("Multiplication: " + multiplication);
            System.out.println("Division is not possible by zero.");
        }

        input.close();
    }
}
