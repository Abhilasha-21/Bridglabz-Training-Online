import java.util.Scanner;

// Class to calculate employee bonus based on years of service
class prob17_EmployeeBonus {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get salary and years of service
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Declare bonus percentage
        double bonusPercentage = 5.0;

        // Initialize bonus amount
        double bonusAmount = 0.0;

        // Check employee eligibility for bonus
        if (salary >= 0 && yearsOfService >= 0) {

            if (yearsOfService > 5) {

                // Calculate bonus amount
                bonusAmount = salary * bonusPercentage / 100;
            }

            // Display bonus amount
            System.out.println("Employee bonus amount: " + bonusAmount);

        } else {

            // Display invalid input message
            System.out.println("Invalid salary or years of service.");
        }

        // Close Scanner
        input.close();
    }
}