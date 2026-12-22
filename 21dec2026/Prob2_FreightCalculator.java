
import java.util.Scanner;

public class Prob2_FreightCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char zone;
        double weight, rate = 0;
        double baseCharge, heavyFee = 0, hazardFee = 0;
        double total;

        System.out.print("Enter Zone (N/S/E/W): ");
        zone = sc.next().charAt(0);

        System.out.print("Enter Weight: ");
        weight = sc.nextDouble();

        System.out.print("Is Cargo Hazardous? (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is Priority Service? (true/false): ");
        boolean priority = sc.nextBoolean();

        switch (zone) {
            case 'N':
                rate = 12;
                break;

            case 'S':
                rate = 15;
                break;

            case 'E':
                rate = 18;
                break;

            case 'W':
                rate = 14;
                break;

            default:
                System.out.println("Invalid Zone");
                return;
        }

        baseCharge = weight * rate;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous) {
            hazardFee = 500;
        }

        total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.println("Zone Base Charge : Rs " + baseCharge);
        System.out.println("Heavy Fee (10%) : Rs " + heavyFee);
        System.out.println("Hazard Escort Fee : Rs " + hazardFee);
        System.out.println("Priority Total : Rs " + total);

        sc.close();
    }
}
