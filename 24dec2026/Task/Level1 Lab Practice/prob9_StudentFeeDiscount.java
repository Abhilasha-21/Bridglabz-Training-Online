import java.util.Scanner;

//Program to calculate student fee discount using user input.

class prob9_StudentFeeDiscount {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept student fee
        System.out.print("Enter student fee: ");
        double fee = input.nextDouble();

        // Accept discount percentage
        System.out.print("Enter discount percentage: ");
        double discountPercent = input.nextDouble();

        // Calculate discount amount
        double discount = fee * discountPercent / 100;

        // Calculate final discounted fee
        double discountedFee = fee - discount;

        // Display the result
        System.out.println("The discount amount is INR " + discount +
                " and final discounted fee is INR " +
                discountedFee);

        input.close();
    }
}
