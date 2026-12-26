import java.util.Scanner;

// Class to print odd and even numbers
class prob1_OddEvenNumbers {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Check whether number is natural
        if (number >= 1) {

            for (int counter = 1; counter <= number; counter++) {

                // Check whether the number is even or odd
                if (counter % 2 == 0) {
                    System.out.println(counter + " is an Even number.");
                } else {
                    System.out.println(counter + " is an Odd number.");
                }
            }

        } else {
            System.out.println("Please enter a positive natural number.");
        }

        input.close();
    }
}