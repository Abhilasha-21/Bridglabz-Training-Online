
import java.util.Scanner;

public class Prob3_NextDate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int day, month, year;
        int daysInMonth;

        System.out.print("Enter Day: ");
        day = sc.nextInt();

        System.out.print("Enter Month: ");
        month = sc.nextInt();

        System.out.print("Enter Year: ");
        year = sc.nextInt();

        if (month == 2) {
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }
        }
        else if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        }
        else {
            daysInMonth = 31;
        }

        if (day < daysInMonth) {
            day++;
        } else {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        System.out.println("Next Date: " + day + "-" + month + "-" + year);

        sc.close();
    }
}
