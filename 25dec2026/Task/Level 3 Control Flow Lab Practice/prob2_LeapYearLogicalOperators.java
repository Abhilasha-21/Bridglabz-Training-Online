import java.util.Scanner;

class LeapYearLogicalOperators {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get year from user
        int year = input.nextInt();

        // Check leap year using logical AND and OR
        if (year >= 1582 &&
            (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {

            System.out.println(year + " is a Leap Year");

        } else {
            System.out.println(year + " is not a Leap Year");
        }

        input.close();
    }
}