import java.util.Scanner;

// Class to implement FizzBuzz using for loop
class prob4_FizzBuzzForLoop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Define divisors for FizzBuzz
        int fizzDivisor = 3;
        int buzzDivisor = 5;

        // Check whether number is positive
        if (number >= 1) {

            for (int counter = 1; counter <= number; counter++) {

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
            }

        } else {
            System.out.println("Please enter a positive integer.");
        }

        input.close();
    }
}