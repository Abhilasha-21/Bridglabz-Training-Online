import java.util.Scanner;

class StudentVotingEligibility {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define constants and array for student ages
        int totalStudents = 10;
        int votingAge = 18;
        int[] ages = new int[totalStudents];

        // Get ages of all students
        System.out.println("Enter ages of 10 students:");

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");

            if (!input.hasNextInt()) {
                System.err.println("Invalid input. Please enter an integer.");
                input.close();
                return;
            }

            ages[i] = input.nextInt();

            if (ages[i] < 0) {
                System.err.println("Invalid age for student " + (i + 1));
                input.close();
                return;
            }
        }

        // Check voting eligibility of each student
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] >= votingAge) {
                System.out.println("The student with age " + ages[i]
                        + " can vote.");
            } else {
                System.out.println("The student with age " + ages[i]
                        + " cannot vote.");
            }
        }

        input.close();
    }
}