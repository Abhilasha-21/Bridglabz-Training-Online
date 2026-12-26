import java.util.Scanner;

// Class to check whether the first number is the smallest
class prob2_CheckSmallestNumber {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get three numbers from user
        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check whether the first number is smaller than or equal to both
        boolean isFirstSmallest =
                number1 <= number2 && number1 <= number3;

        System.out.println("Is the first number the smallest? "
                + isFirstSmallest);
        
        input.close();
    }
}