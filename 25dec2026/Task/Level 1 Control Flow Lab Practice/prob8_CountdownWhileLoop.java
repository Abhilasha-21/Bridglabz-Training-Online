import java.util.Scanner;

// Class to perform countdown using while loop
class prob8_CountdownWhileLoop {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get countdown starting number
        System.out.print("Enter countdown number: ");
        int counter = input.nextInt();

        // Check whether countdown number is valid
        if (counter >= 1) {

            // Run while loop until counter reaches zero
            while (counter >= 1) {

                // Display current countdown number
                System.out.println(counter);

                // Decrement counter
                counter--;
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