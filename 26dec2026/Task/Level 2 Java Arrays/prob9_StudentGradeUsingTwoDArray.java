import java.util.Scanner;

class StudentGradeUsingTwoDArray {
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

        // Define subject column positions
        int physicsColumn = 0;
        int chemistryColumn = 1;
        int mathsColumn = 2;

        int numberOfSubjects = 3;
        double maximumMarks = 100.0;

        // Create 2D array and result arrays
        double[][] marks = new double[numberOfStudents][numberOfSubjects];
        double[] percentages = new double[numberOfStudents];
        String[] grades = new String[numberOfStudents];

        // Get marks for each student
        for (int i = 0; i < marks.length; i++) {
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

                // Validate marks
                if (physics < 0 || physics > maximumMarks
                        || chemistry < 0 || chemistry > maximumMarks
                        || maths < 0 || maths > maximumMarks) {
                    System.err.println("Marks must be between 0 and 100.");
                    continue;
                }

                marks[i][physicsColumn] = physics;
                marks[i][chemistryColumn] = chemistry;
                marks[i][mathsColumn] = maths;
                break;
            }
        }

        // Calculate percentages and grades
        for (int i = 0; i < marks.length; i++) {
            double totalMarks = 0;

            for (int j = 0; j < marks[i].length; j++) {
                totalMarks += marks[i][j];
            }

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

        // Display student results
        System.out.println("\nStudent Results:");

        for (int i = 0; i < marks.length; i++) {
            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + marks[i][physicsColumn]);
            System.out.println("Chemistry: " + marks[i][chemistryColumn]);
            System.out.println("Maths: " + marks[i][mathsColumn]);
            System.out.println("Percentage: " + percentages[i] + "%");
            System.out.println("Grade: " + grades[i]);
        }

        input.close();
    }
}