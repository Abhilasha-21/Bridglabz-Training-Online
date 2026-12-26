import java.util.Scanner;

// Class to identify odd and even numbers
class prob16_OddEvenNumbers {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check whether number is natural
        if (number >= 1) {

            // Iterate from 1 to the entered number
            for (int counter = 1; counter <= number; counter++) {

                // Check whether current number is even or odd
                if (counter % 2 == 0) {

                    // Display even number
                    System.out.println(counter + " is an even number.");

                } else {

                    // Display odd number
                    System.out.println(counter + " is an odd number.");
                }
            }

        } else {

            // Display invalid number message
            System.out.println("Enter a positive natural number.");
        }

        // Close Scanner
        input.close();
    }
}