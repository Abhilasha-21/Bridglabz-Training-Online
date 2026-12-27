import java.util.Scanner;

class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define constants and arrays for 10 employees
        int totalEmployees = 10;
        double[] salaries = new double[totalEmployees];
        double[] yearsOfService = new double[totalEmployees];
        double[] bonuses = new double[totalEmployees];
        double[] newSalaries = new double[totalEmployees];

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Accept salary and years of service for each employee
        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Employee " + (i + 1));

            while (true) {
                System.out.print("Enter salary: ");

                if (!input.hasNextDouble()) {
                    System.err.println("Invalid salary. Enter a numeric value.");
                    input.next();
                    continue;
                }

                double salary = input.nextDouble();

                if (salary <= 0) {
                    System.err.println("Salary must be greater than zero.");
                    continue;
                }

                System.out.print("Enter years of service: ");

                if (!input.hasNextDouble()) {
                    System.err.println("Invalid service years. Enter a number.");
                    input.next();
                    continue;
                }

                double serviceYears = input.nextDouble();

                if (serviceYears < 0) {
                    System.err.println("Years of service cannot be negative.");
                    continue;
                }

                salaries[i] = salary;
                yearsOfService[i] = serviceYears;
                break;
            }
        }

        // Calculate bonus and new salary for each employee
        for (int i = 0; i < salaries.length; i++) {
            double bonusRate;

            if (yearsOfService[i] > 5) {
                bonusRate = 0.05;
            } else if (yearsOfService[i] < 5) {
                bonusRate = 0.02;
            } else {
                bonusRate = 0.0;
            }

            bonuses[i] = salaries[i] * bonusRate;
            newSalaries[i] = salaries[i] + bonuses[i];

            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        // Display individual employee details
        System.out.println("\nEmployee Salary Details:");

        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Employee " + (i + 1));
            System.out.println("Old Salary: " + salaries[i]);
            System.out.println("Years of Service: " + yearsOfService[i]);
            System.out.println("Bonus: " + bonuses[i]);
            System.out.println("New Salary: " + newSalaries[i]);
        }

        // Display company totals
        System.out.println("\nTotal Bonus Payout: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);

        input.close();
    }
}