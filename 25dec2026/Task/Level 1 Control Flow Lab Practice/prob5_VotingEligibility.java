import java.util.Scanner;

// Class to check voting eligibility
class prob5_VotingEligibility {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get age from user
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        // Declare minimum voting age
        int votingAge = 18;

        // Check voting eligibility
        if (age >= votingAge) {

            // Display eligible message
            System.out.println("The person's age is " + age
                    + " and can vote.");

        } else if (age >= 0) {

            // Display not eligible message
            System.out.println("The person's age is " + age
                    + " and cannot vote.");

        } else {

            // Handle invalid age
            System.out.println("Invalid age entered.");
        }

        // Close Scanner
        input.close();
    }
}