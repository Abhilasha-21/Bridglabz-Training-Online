import java.util.Scanner;

class BMIMultiplePersons {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number of persons
        System.out.print("Enter number of persons: ");

        if (!input.hasNextInt()) {
            System.err.println("Invalid input. Enter an integer.");
            input.close();
            return;
        }

        int numberOfPersons = input.nextInt();

        if (numberOfPersons <= 0) {
            System.err.println("Number of persons must be positive.");
            input.close();
            return;
        }

        // Create arrays for person details
        double[] weights = new double[numberOfPersons];
        double[] heights = new double[numberOfPersons];
        double[] bmiValues = new double[numberOfPersons];
        String[] weightStatus = new String[numberOfPersons];

        // Get weight and height of each person
        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("\nPerson " + (i + 1));

            while (true) {
                System.out.print("Enter weight in kg: ");

                if (!input.hasNextDouble()) {
                    System.err.println("Invalid weight. Enter a number.");
                    input.next();
                    continue;
                }

                double weight = input.nextDouble();

                if (weight <= 0) {
                    System.err.println("Weight must be positive.");
                    continue;
                }

                System.out.print("Enter height in cm: ");

                if (!input.hasNextDouble()) {
                    System.err.println("Invalid height. Enter a number.");
                    input.next();
                    continue;
                }

                double height = input.nextDouble();

                if (height <= 0) {
                    System.err.println("Height must be positive.");
                    continue;
                }

                weights[i] = weight;
                heights[i] = height;
                break;
            }
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < numberOfPersons; i++) {
            double heightInMeters = heights[i] / 100;
            bmiValues[i] = weights[i] / (heightInMeters * heightInMeters);

            if (bmiValues[i] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmiValues[i] < 25.0) {
                weightStatus[i] = "Normal";
            } else if (bmiValues[i] < 40.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display details of all persons
        System.out.println("\nBMI Details:");

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + weights[i] + " kg");
            System.out.println("Height: " + heights[i] + " cm");
            System.out.println("BMI: " + bmiValues[i]);
            System.out.println("Status: " + weightStatus[i]);
        }

        input.close();
    }
}