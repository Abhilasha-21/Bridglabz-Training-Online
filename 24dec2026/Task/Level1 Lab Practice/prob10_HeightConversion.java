import java.util.Scanner;

//Program to convert height from centimeters into feet and inches.

class prob10_HeightConversion {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept height in centimeters
        System.out.print("Enter your height in centimeters: ");
        double heightCm = input.nextDouble();

        // Store conversion values
        double centimetersPerInch = 2.54;
        int inchesPerFoot = 12;

        // Convert centimeters into total inches
        double totalInches = heightCm / centimetersPerInch;

        // Calculate feet
        int feet = (int) (totalInches / inchesPerFoot);

        // Calculate remaining inches
        double inches = totalInches - (feet * inchesPerFoot);

        // Display the result
        System.out.println("Your Height in cm is " + heightCm +
                " while in feet is " + feet +
                " and inches is " + inches);

        input.close();
    }
}
