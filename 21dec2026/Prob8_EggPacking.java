
import java.util.Scanner;

public class Prob8_EggPacking {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int eggs, trays, leftover;

        System.out.print("Enter Total Eggs: ");
        eggs = sc.nextInt();

        trays = eggs / 12;

        leftover = eggs % 12;

        System.out.println("Total Eggs : " + eggs);
        System.out.println("Full Trays(12): " + trays);
        System.out.println("Leftover Eggs : " + leftover);

        sc.close();
    }
}
