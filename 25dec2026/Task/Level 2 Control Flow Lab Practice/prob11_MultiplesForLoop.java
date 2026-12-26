import java.util.Scanner;

// Class to find multiples of a number below 100
class prob11_MultiplesForLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number below 100: ");
        int number = input.nextInt();

        // Define upper limit
        int upperLimit = 100;

        // Validate number
        if (number > 0 && number < upperLimit) {

            System.out.println("Multiples of " + number + " below 100:");

            // Check multiples in descending order
            for (int counter = upperLimit - 1; counter >= 1; counter--) {

                if (counter % number != 0) {
                    // Skip numbers that are not multiples
                    continue;
                }

                System.out.println(counter);
            }

        } else {
            System.out.println("Enter a positive number less than 100.");
        }

        input.close();
    }
}