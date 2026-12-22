
import java.util.Scanner;

public class Prob1_TaxCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double income, baseTax = 0, cess, totalTax, netIncome;

        System.out.print("Enter Annual Income: ");
        income = sc.nextDouble();

        
        if (income > 300000) {
            baseTax += 400000 * 0.05;
        }

        if (income > 700000) {
            if (income >= 1200000) {
                baseTax += 500000 * 0.10;
            } else {
                baseTax += (income - 700000) * 0.10;
            }
        }

        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
        }

        cess = baseTax * 0.04;

        totalTax = baseTax + cess;

        netIncome = income - totalTax;

        System.out.println("Base Tax : Rs " + baseTax);
        System.out.println("Cess (4%) : Rs " + cess);
        System.out.println("Total Tax : Rs " + totalTax);
        System.out.println("Net Take-Home : Rs " + netIncome);

        sc.close();
    }
}

