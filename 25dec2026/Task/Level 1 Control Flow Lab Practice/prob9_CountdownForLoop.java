import java.util.Scanner;

// Class to perform countdown using for loop
class prob9_CountdownForLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get countdown starting number
        System.out.print("Enter countdown number: ");
        int number = input.nextInt();

        // Check whether countdown number is valid
        if (number >= 1) {

            // Run for loop from number down to 1
            for (int counter = number; counter >= 1; counter--) {

                // Display current countdown number
                System.out.println(counter);
            }

            // Display launch message
            System.out.println("Rocket launched!");

        } else {

            // Display invalid input message
            System.out.println("Enter a positive number.");
        }

        // Close Scanner
        input.close();
    }
}