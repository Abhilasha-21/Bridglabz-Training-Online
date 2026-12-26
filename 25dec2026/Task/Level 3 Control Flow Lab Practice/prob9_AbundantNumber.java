import java.util.Scanner;

class AbundantNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number from user
        int number = input.nextInt();

        int sum = 0;

        // Find and add all proper divisors of the number
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum = sum + i;
            }
        }

        // Check whether sum of divisors is greater than number
        if (number > 0 && sum > number) {
            System.out.println(number + " is an Abundant Number");
        } else {
            System.out.println(number + " is not an Abundant Number");
        }

        input.close();
    }
}