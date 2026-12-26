import java.util.Scanner;

// Program to divide chocolates equally among children

class prob10_DivideChocolates {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept total number of chocolates
        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = input.nextInt();

        // Accept number of children
        System.out.print("Enter number of children: ");
        int numberOfChildren = input.nextInt();

        // Calculate chocolates per child
        int chocolatesPerChild = numberOfChocolates /
                numberOfChildren;

        // Calculate remaining chocolates
        int remainingChocolates = numberOfChocolates %
                numberOfChildren;

        // Display the result
        System.out.println("The number of chocolates each child gets is " +
                chocolatesPerChild +
                " and the number of remaining chocolates are " +
                remainingChocolates);

        input.close();
    }
}
