import java.util.Scanner;

//Program to calculate the total purchase price.

class prob15_PurchasePrice {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept unit price
        System.out.print("Enter unit price of item: ");
        double unitPrice = input.nextDouble();

        // Accept quantity
        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();

        // Calculate total purchase price
        double totalPrice = unitPrice * quantity;

        // Display the result
        System.out.println("The total purchase price is INR " +
                totalPrice + " if the quantity is " +
                quantity + " and unit price is INR " +
                unitPrice);

        input.close();
    }
}
