import java.util.Scanner;

class BMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get weight in kilograms and height in centimeters
        double weight = input.nextDouble();
        double heightInCm = input.nextDouble();

        // Convert height from centimeters to meters
        double heightInMeters = heightInCm / 100;

        // Calculate BMI
        double bmi = weight / (heightInMeters * heightInMeters);

        String weightStatus;

        // Determine weight status
        if (bmi < 18.5) {
            weightStatus = "Underweight";
        } else if (bmi < 25) {
            weightStatus = "Normal weight";
        } else if (bmi < 30) {
            weightStatus = "Overweight";
        } else {
            weightStatus = "Obese";
        }

        // Display BMI and weight status
        System.out.println("BMI: " + bmi);
        System.out.println("Weight Status: " + weightStatus);

        input.close();
    }
}