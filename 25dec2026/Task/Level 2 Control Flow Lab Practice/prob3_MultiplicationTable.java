import java.util.Scanner;

// Class to print multiplication table from 6 to 9
class prob3_MultiplicationTable {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Define multiplication table range
        int startValue = 6;
        int endValue = 9;

        // Generate multiplication table
        for (int counter = startValue; counter <= endValue; counter++) {

            int result = number * counter;

            System.out.println(number + " * " + counter + " = " + result);
        }

        input.close();
    }
}