import java.util.Scanner;
public class prob1_WaterSupplyBill {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        final double FIRST_RATE = 15.0;
        final double SECOND_RATE = 28.0;
        final double THIRD_RATE = 42.0;
        final double REBATE_AMOUNT = 100.0;
        final double LEVY_RATE = 0.12;


        System.out.print("Enter water usage in kL: ");
        double usage = scanner.nextDouble();

        if (usage < 0) {
            System.out.println("Invalid input! Usage cannot be negative.");
            scanner.close();
            return;
        }

        double usageCharge;

        if (usage <= 20) {
            usageCharge = usage * FIRST_RATE;
        }
        else if (usage <= 50) {
            usageCharge = (20 * FIRST_RATE)
                    + ((usage - 20) * SECOND_RATE);
        }
        else {
            usageCharge = (20 * FIRST_RATE)
                    + (30 * SECOND_RATE)
                    + ((usage - 50) * THIRD_RATE);
        }

        double rebate = 0.0;
        double levy = 0.0;

        if (usage < 15) {
            rebate = REBATE_AMOUNT;
        }

        else if (usage > 60) {
            levy = usageCharge * LEVY_RATE;
        }

        double totalBill = usageCharge - rebate + levy;

        System.out.printf("Usage Charge: Rs %.2f%n", usageCharge);
        System.out.printf("Rebate: Rs %.2f%n", rebate);
        System.out.printf("Levy (12%%): Rs %.2f%n", levy);
        System.out.printf("Total Bill: Rs %.2f%n", totalBill);

        // Close Scanner
        scanner.close();
    }
}
