import java.util.Scanner;

class PrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number from user
        int number = input.nextInt();

        boolean isPrime = true;

        // Prime numbers must be greater than 1
        if (number <= 1) {
            isPrime = false;
        } else {

            // Check whether the number has any divisor other than 1
            for (int i = 2; i <= number / 2; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Display result
        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }

        input.close();
    }
}