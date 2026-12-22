
import java.util.Scanner;

public class Prob7_FuelCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double distance, mileage, petrolPrice;
        double fuelNeeded, totalCost, share;
        int friends;

        System.out.print("Enter Distance: ");
        distance = sc.nextDouble();

        System.out.print("Enter Mileage: ");
        mileage = sc.nextDouble();

        System.out.print("Enter Petrol Price: ");
        petrolPrice = sc.nextDouble();

        System.out.print("Enter Number of Friends: ");
        friends = sc.nextInt();

        fuelNeeded = distance / mileage;

        totalCost = fuelNeeded * petrolPrice;

        share = totalCost / friends;

        System.out.printf("Fuel Needed : %.2f L%n", fuelNeeded);
        System.out.printf("Total Fuel Cost : Rs %.2f%n", totalCost);
        System.out.printf("Share Per Head : Rs %.2f%n", share);

        sc.close();
    }
}
