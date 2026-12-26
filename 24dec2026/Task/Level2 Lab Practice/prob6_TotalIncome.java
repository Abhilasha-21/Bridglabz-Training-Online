import java.util.Scanner;

// Program to calculate total income of a person

class prob6_TotalIncome {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept salary
        System.out.print("Enter salary in INR: ");
        double salary = input.nextDouble();

        // Accept bonus
        System.out.print("Enter bonus in INR: ");
        double bonus = input.nextDouble();

        // Calculate total income
        double totalIncome = salary + bonus;

        // Display the result
        System.out.println("The salary is INR " + salary +
                " and bonus is INR " + bonus +
                ". Hence Total Income is INR " + totalIncome);

        input.close();
    }
}
