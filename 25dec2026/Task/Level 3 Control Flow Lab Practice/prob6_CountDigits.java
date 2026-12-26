import java.util.Scanner;

class CountDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get integer from user
        int number = input.nextInt();

        // Convert to long to safely handle negative integers
        long tempNumber = Math.abs((long) number);
        int count = 0;

        // Count digits by removing the last digit
        while (tempNumber != 0) {
            tempNumber = tempNumber / 10;
            count++;
        }

        // Zero contains one digit
        if (number == 0) {
            count = 1;
        }

        // Display digit count
        System.out.println("Number of digits: " + count);

        input.close();
    }
}