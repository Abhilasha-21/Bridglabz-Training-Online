import java.util.Scanner;

class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number from user
        int number = input.nextInt();

        int originalNumber = number;
        int tempNumber = number;
        long sum = 0;

        // Extract each digit and calculate its cube
        while (tempNumber != 0) {
            int digit = tempNumber % 10;
            long cube = (long) digit * digit * digit;

            sum = sum + cube;

            // Remove the last digit
            tempNumber = tempNumber / 10;
        }

        // Check whether sum equals the original number
        if (number >= 0 && sum == originalNumber) {
            System.out.println(originalNumber + " is an Armstrong Number");
        } else {
            System.out.println(originalNumber + " is not an Armstrong Number");
        }

        input.close();
    }
}