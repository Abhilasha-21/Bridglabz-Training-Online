import java.util.Scanner;

public class prob2_ExactChange {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.print("Enter amount paid: Rs ");
        int amountPaid = scanner.nextInt();

        System.out.print("Enter ticket fare: Rs ");
        int ticketFare = scanner.nextInt();

        if (amountPaid < 0 || ticketFare < 0) {
            System.out.println("Invalid input! Amount cannot be negative.");
            scanner.close();
            return;
        }

        if (amountPaid < ticketFare) {
            System.out.println("Insufficient payment!");
            scanner.close();
            return;
        }

        int change = amountPaid - ticketFare;

        System.out.println("Change Owed: Rs " + change);

        int remainingChange = change;

        for (int i = 0; i < denominations.length; i++) {

            int denomination = denominations[i];

            int count = remainingChange / denomination;

            remainingChange = remainingChange % denomination;

            if (count > 0) {
                System.out.print(denomination + "x" + count + " | ");
            }
        }
        System.out.println();

        scanner.close();
    }
}
