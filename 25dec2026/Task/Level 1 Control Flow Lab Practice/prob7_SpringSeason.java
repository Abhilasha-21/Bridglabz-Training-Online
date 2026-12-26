import java.util.Scanner;

// Class to check whether the given date falls in spring season
class prob7_SpringSeason {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get month and day from user
        System.out.print("Enter month (1-12): ");
        int month = input.nextInt();

        System.out.print("Enter day: ");
        int day = input.nextInt();

        // Declare spring season boundaries
        int startMonth = 3;
        int startDay = 20;
        int endMonth = 6;
        int endDay = 20;

        // Check whether the date is valid
        boolean isValidDate = false;

        if (month >= 1 && month <= 12) {
            if (day >= 1 && day <= 31) {
                isValidDate = true;
            }
        }

        // Check whether the date falls in spring season
        if (!isValidDate) {
            System.out.println("Invalid date entered.");

        } else if ((month == startMonth && day >= startDay)
                || (month > startMonth && month < endMonth)
                || (month == endMonth && day <= endDay)) {

            // Display spring season message
            System.out.println("It's a Spring Season.");

        } else {

            // Display not spring season message
            System.out.println("Not a Spring Season.");
        }

        // Close Scanner
        input.close();
    }
}