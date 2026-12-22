
import java.util.Scanner;

public class Prob6_BakeryBill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int loaves, buns;
        double breadTotal, bunTotal, bagFee = 5, total;

        System.out.print("Enter Number of Loaves: ");
        loaves = sc.nextInt();

        System.out.print("Enter Number of Butter Buns: ");
        buns = sc.nextInt();

        breadTotal = loaves * 40;

        bunTotal = buns * 15;

        total = breadTotal + bunTotal + bagFee;

        System.out.println("Bread Loaves (" + loaves + " x Rs 40.00): Rs " + breadTotal);
        System.out.println("Butter Buns (" + buns + " x Rs 15.00): Rs " + bunTotal);
        System.out.println("Carry Bag Fee : Rs " + bagFee);
        System.out.println("Total Payable : Rs " + total);

        sc.close();
    }
}
