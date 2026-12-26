import java.util.Scanner;

class LeapYearMultipleIf {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get year from user
        int year = input.nextInt();

        // Check whether the year belongs to Gregorian calendar
        if (year >= 1582) {

            // Check leap year conditions
            if (year % 400 == 0) {
                System.out.println(year + " is a Leap Year");
            } else if (year % 100 == 0) {
                System.out.println(year + " is not a Leap Year");
            } else if (year % 4 == 0) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }

        } else {
            System.out.println("Year must be 1582 or greater");
        }

        input.close();
    }
}