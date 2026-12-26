import java.util.Scanner;

// Class to print multiplication table from 6 to 9
class prob18_MultiplicationTable {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Declare starting and ending values
        int startValue = 6;
        int endValue = 9;

        // Generate multiplication table from 6 to 9
        for (int counter = startValue; counter <= endValue; counter++) {

            // Calculate multiplication result
            int result = number * counter;

            // Display multiplication expression
            System.out.println(number + " * " + counter
                    + " = " + result);
        }

        // Close Scanner
        input.close();
    }
}