import java.util.Scanner;

public class Pract1_ArmStrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int count = 0;
        int sum = 0;

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = num;

        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;

            for (int i = 1; i <= count; i++) {
                power = power * digit;
            }

            sum = sum + power;
            temp = temp / 10;
        }

        if (sum == num) {
            System.out.println("Special Match");
        } else {
            System.out.println("Regular");
        }

        sc.close();
    }
}