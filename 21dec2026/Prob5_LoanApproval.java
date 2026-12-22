
import java.util.Scanner;

public class Prob5_LoanApproval {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score;
        double income, debt;

        System.out.print("Enter Credit Score: ");
        score = sc.nextInt();

        System.out.print("Enter Annual Income: ");
        income = sc.nextDouble();

        System.out.print("Enter Debt Ratio: ");
        debt = sc.nextDouble();

        if (score < 600) {
            System.out.println("Loan Decision: Rejected");
        }
        else if (score >= 750 && debt <= 40) {
            System.out.println("Loan Decision: Approved (Prime 9.0%)");
        }
        else if (score >= 600 && score <= 749 &&
                 debt <= 35 && income >= 400000) {
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        }
        else {
            System.out.println("Loan Decision: Manual Review");
        }

        sc.close();
    }
}
