import java.util.Scanner;

// Program to perform integer operations

class prob2_IntOperation {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept three integer values
        System.out.print("Enter value of a: ");
        int a = input.nextInt();

        System.out.print("Enter value of b: ");
        int b = input.nextInt();

        System.out.print("Enter value of c: ");
        int c = input.nextInt();

        // Perform integer operations
        int operation1 = a + b * c;
        int operation2 = a * b + c;
        int operation3 = c + a / b;
        int operation4 = a % b + c;

        // Display the results
        System.out.println("The results of Int Operations are " +
                operation1 + ", " + operation2 +
                ", " + operation3 + " and " + operation4);

        input.close();
    }
}
