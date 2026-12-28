import java.util.Scanner;

public class prob3_TrainArrivalTime {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter departure hour (0-23): ");
        int hour = scanner.nextInt();

        System.out.print("Enter departure minute (0-59): ");
        int minute = scanner.nextInt();

        System.out.print("Enter travel duration in minutes: ");
        int duration = scanner.nextInt();

        if (hour < 0 || hour > 23 ||
                minute < 0 || minute > 59 ||
                duration < 0) {

            System.out.println("Invalid input!");
            scanner.close();
            return;
        }

        final int MINUTES_IN_DAY = 1440;

        int totalMinutes = (hour * 60) + minute;

        totalMinutes = totalMinutes + duration;

        int daysAhead = totalMinutes / MINUTES_IN_DAY;

        int remainingMinutes = totalMinutes % MINUTES_IN_DAY;

        int arrivalHour = remainingMinutes / 60;

        int arrivalMinute = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d",
                arrivalHour, arrivalMinute);

        System.out.println(" (+" + daysAhead + " day)");

        // Close Scanner
        scanner.close();
    }
}
