
import java.util.Scanner;

public class Prob4_ClockAngle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hour, minute;
        double hourAngle, minuteAngle, angle;

        System.out.print("Enter Hour: ");
        hour = sc.nextInt();

        System.out.print("Enter Minute: ");
        minute = sc.nextInt();

        // Calculate hour hand angle
        hourAngle = (hour % 12) * 30 + minute * 0.5;

        // Calculate minute hand angle
        minuteAngle = minute * 6;

        // Find difference
        angle = Math.abs(hourAngle - minuteAngle);

        // Find smaller angle
        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute + " -> " + angle + " degrees");

        sc.close();
    }
}
