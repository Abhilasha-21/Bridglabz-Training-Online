import java.util.Scanner;

class BMIUsingTwoDArray {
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

        // Create 2D array for weight, height and BMI
        int weightColumn = 0;
        int heightColumn = 1;
        int bmiColumn = 2;

        double[][] personData = new double[numberOfPersons][3];
        String[] weightStatus = new String[numberOfPersons];

        // Get weight and height of each person
        for (int i = 0; i < personData.length; i++) {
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

                personData[i][weightColumn] = weight;
                personData[i][heightColumn] = height;
                break;
            }
        }

        // Calculate BMI and determine weight status
        for (int i = 0; i < personData.length; i++) {
            double heightInMeters = personData[i][heightColumn] / 100;

            double bmi = personData[i][weightColumn]
                    / (heightInMeters * heightInMeters);

            personData[i][bmiColumn] = bmi;

            if (bmi < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi < 25.0) {
                weightStatus[i] = "Normal";
            } else if (bmi < 40.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display person details
        System.out.println("\nBMI Details:");

        for (int i = 0; i < personData.length; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + personData[i][weightColumn] + " kg");
            System.out.println("Height: " + personData[i][heightColumn] + " cm");
            System.out.println("BMI: " + personData[i][bmiColumn]);
            System.out.println("Status: " + weightStatus[i]);
        }

        input.close();
    }
}