import java.util.Scanner;

class HarshadNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number from user
        int number = input.nextInt();

        int tempNumber = number;
        int sum = 0;

        // Calculate sum of digits
        while (tempNumber != 0) {
            int digit = tempNumber % 10;
            sum = sum + digit;

            // Remove the last digit
            tempNumber = tempNumber / 10;
        }

        // Check divisibility by sum of digits
        if (number > 0 && sum != 0 && number % sum == 0) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is not a Harshad Number");
        }

        input.close();
    }
}