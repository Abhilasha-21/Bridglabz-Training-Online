import java.util.Scanner;

// Program to calculate simple interest

class prob11_SimpleInterest {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept principal amount
        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        // Accept rate of interest
        System.out.print("Enter rate of interest: ");
        double rate = input.nextDouble();

        // Accept time
        System.out.print("Enter time in years: ");
        double time = input.nextDouble();

        // Store percentage value
        double percentage = 100.0;

        // Calculate simple interest
        double simpleInterest = (principal * rate * time) /
                percentage;

        // Display the result
        System.out.println("The Simple Interest is " + simpleInterest +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time + " years");

        input.close();
    }
}
