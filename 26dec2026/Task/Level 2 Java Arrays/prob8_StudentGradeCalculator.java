import java.util.Scanner;

class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number of students
        System.out.print("Enter number of students: ");

        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Enter an integer.");
            input.close();
            return;
        }

        int numberOfStudents = input.nextInt();

        if (numberOfStudents <= 0) {
            System.err.println("Number of students must be positive.");
            input.close();
            return;
        }

        // Define arrays for marks, percentages and grades
        double[] physicsMarks = new double[numberOfStudents];
        double[] chemistryMarks = new double[numberOfStudents];
        double[] mathsMarks = new double[numberOfStudents];
        double[] percentages = new double[numberOfStudents];
        String[] grades = new String[numberOfStudents];

        double maximumMarks = 100.0;
        int numberOfSubjects = 3;

        // Get marks for all three subjects
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nStudent " + (i + 1));

            while (true) {
                System.out.print("Enter Physics marks: ");

                if (!input.hasNextDouble()) {
                    System.err.println("Invalid marks. Enter a number.");
                    input.next();
                    continue;
                }

                double physics = input.nextDouble();

                System.out.print("Enter Chemistry marks: ");

                if (!input.hasNextDouble()) {
                    System.err.println("Invalid marks. Enter a number.");
                    input.next();
                    continue;
                }

                double chemistry = input.nextDouble();

                System.out.print("Enter Maths marks: ");

                if (!input.hasNextDouble()) {
                    System.err.println("Invalid marks. Enter a number.");
                    input.next();
                    continue;
                }

                double maths = input.nextDouble();

                // Validate marks range
                if (physics < 0 || physics > maximumMarks
                        || chemistry < 0 || chemistry > maximumMarks
                        || maths < 0 || maths > maximumMarks) {
                    System.err.println("Marks must be between 0 and 100.");
                    continue;
                }

                physicsMarks[i] = physics;
                chemistryMarks[i] = chemistry;
                mathsMarks[i] = maths;
                break;
            }
        }

        // Calculate percentage and grade
        for (int i = 0; i < numberOfStudents; i++) {
            double totalMarks = physicsMarks[i]
                    + chemistryMarks[i] + mathsMarks[i];

            double totalMaximumMarks = maximumMarks * numberOfSubjects;

            percentages[i] = (totalMarks / totalMaximumMarks) * 100;

            if (percentages[i] >= 80) {
                grades[i] = "A";
            } else if (percentages[i] >= 70) {
                grades[i] = "B";
            } else if (percentages[i] >= 60) {
                grades[i] = "C";
            } else if (percentages[i] >= 50) {
                grades[i] = "D";
            } else if (percentages[i] >= 40) {
                grades[i] = "E";
            } else {
                grades[i] = "R";
            }
        }

        // Display student marks, percentages and grades
        System.out.println("\nStudent Results:");

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + physicsMarks[i]);
            System.out.println("Chemistry: " + chemistryMarks[i]);
            System.out.println("Maths: " + mathsMarks[i]);
            System.out.println("Percentage: " + percentages[i] + "%");
            System.out.println("Grade: " + grades[i]);
        }

        input.close();
    }
}