import java.util.Scanner;

public class prob4_ParcelPriority {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Is parcel fragile? (true/false): ");
        boolean isFragile = scanner.nextBoolean();

        System.out.print("Is parcel perishable? (true/false): ");
        boolean isPerishable = scanner.nextBoolean();

        System.out.print("Is express delivery required? (true/false): ");
        boolean isExpress = scanner.nextBoolean();

        System.out.print("Enter delivery distance in km: ");
        int distance = scanner.nextInt();

        if (distance < 0) {
            System.out.println("Invalid distance!");
            scanner.close();
            return;
        }

        int priorityScore = 0;

        if (isFragile) {
            priorityScore = priorityScore + 40;
        }

        if (isPerishable) {
            priorityScore = priorityScore + 50;
        }

        if (isExpress) {
            priorityScore = priorityScore + 30;
        }

        if (distance > 200) {
            priorityScore = priorityScore + 20;
        }

        String priorityTier;

        if (priorityScore >= 80) {
            priorityTier = "Tier-1 Urgent";
        }
        else if (priorityScore >= 40) {
            priorityTier = "Tier-2 Fast";
        }
        else {
            priorityTier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + priorityScore);
        System.out.println("Tier: " + priorityTier);

        scanner.close();
    }
}
