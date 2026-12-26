import java.util.Scanner;

// Class to calculate employee bonus
class prob2_EmployeeBonus {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Get employee salary and years of service
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Initialize bonus details
        double bonusPercentage = 5.0;
        double bonusAmount = 0.0;

        // Validate inputs and calculate bonus
        if (salary >= 0 && yearsOfService >= 0) {

            if (yearsOfService > 5) {
                bonusAmount = salary * bonusPercentage / 100;
            }

            System.out.println("Employee bonus amount: " + bonusAmount);

        } else {
            System.out.println("Invalid salary or years of service.");
        }

        input.close();
    }
}