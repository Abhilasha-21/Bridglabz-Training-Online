import java.util.Scanner;

// Class to implement FizzBuzz using while loop
class prob5_FizzBuzzWhileLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Initialize divisors and counter
        int fizzDivisor = 3;
        int buzzDivisor = 5;
        int counter = 1;

        // Check whether number is positive
        if (number >= 1) {

            while (counter <= number) {

                // Check divisibility by both 3 and 5 first
                if (counter % fizzDivisor == 0
                        && counter % buzzDivisor == 0) {
                    System.out.println("FizzBuzz");

                } else if (counter % fizzDivisor == 0) {
                    System.out.println("Fizz");

                } else if (counter % buzzDivisor == 0) {
                    System.out.println("Buzz");

                } else {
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