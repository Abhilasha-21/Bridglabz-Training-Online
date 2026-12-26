import java.util.Scanner;

// Class to find factors using for loop
class prob7_FactorsForLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Check whether number is positive
        if (number > 0) {

            System.out.println("Factors of " + number + " are:");

            // Check divisibility from 1 to the entered number
            for (int counter = 1; counter <= number; counter++) {

                if (number % counter == 0) {
                    System.out.println(counter);
                }
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}