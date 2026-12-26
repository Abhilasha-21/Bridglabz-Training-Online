import java.util.ArrayList;
import java.util.Scanner;

public class prob1_PrimeFactorization {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int number = input.nextInt();

        ArrayList<Integer> factors = new ArrayList<>();

        for (int divisor = 2; divisor <= number / divisor; divisor++) {

            while (number % divisor == 0) {

                factors.add(divisor);

                number = number / divisor;
            }
        }

        if (number > 1) {
            factors.add(number);
        }

        System.out.println("Prime Factors: " + factors);

        input.close();
    }
}
