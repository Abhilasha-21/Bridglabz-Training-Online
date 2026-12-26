import java.util.Scanner;

// Class to check whether a number is divisible by 5
class prob1_CheckDivisibility {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Declare divisor and check divisibility
        int divisor = 5;
        boolean isDivisible = number % divisor == 0;

        System.out.println("Is the number " + number +
                " divisible by 5? " + isDivisible);

        input.close();
    }
}