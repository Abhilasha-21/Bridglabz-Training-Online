import java.util.Scanner;

// Class to find multiples of a number using while loop
class prob13_MultiplesWhileLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number below 100: ");
        int number = input.nextInt();

        // Define upper limit
        int upperLimit = 100;

        // Validate number
        if (number > 0 && number < upperLimit) {

            int counter = upperLimit - 1;

            System.out.println("Multiples of " + number + " below 100:");

            // Check multiples in descending order
            while (counter >= 1) {

                if (counter % number != 0) {
                    counter--;
                    continue;
                }

                System.out.println(counter);
                counter--;
            }

        } else {
            System.out.println("Enter a positive number less than 100.");
        }

        input.close();
    }
}