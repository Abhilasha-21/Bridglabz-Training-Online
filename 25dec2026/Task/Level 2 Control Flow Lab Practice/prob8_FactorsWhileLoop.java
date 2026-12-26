import java.util.Scanner;

// Class to find factors using while loop
class prob8_FactorsWhileLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Check whether number is positive
        if (number > 0) {

            int counter = 1;

            System.out.println("Factors of " + number + " are:");

            // Check divisibility using while loop
            while (counter <= number) {

                if (number % counter == 0) {
                    System.out.println(counter);
                }

                counter++;
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}