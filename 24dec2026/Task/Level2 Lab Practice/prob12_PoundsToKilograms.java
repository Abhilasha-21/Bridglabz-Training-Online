import java.util.Scanner;

// Program to convert weight from pounds into kilograms

class prob12_PoundsToKilograms {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept weight in pounds
        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();

        // Store conversion factor
        double poundsPerKilogram = 2.2;

        // Calculate weight in kilograms
        double weightInKg = weight / poundsPerKilogram;

        // Display the result
        System.out.println("The weight of the person in pound is " +
                weight + " and in kg is " + weightInKg);

        input.close();
    }
}
