import java.util.Scanner;

// Program to convert Celsius into Fahrenheit

class prob4_CelsiusToFahrenheit {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept temperature in Celsius
        System.out.print("Enter temperature in Celsius: ");
        double celsius = input.nextDouble();

        // Store conversion values
        double conversionNumerator = 9.0;
        double conversionDenominator = 5.0;
        double freezingPointOffset = 32.0;

        // Calculate temperature in Fahrenheit
        double fahrenheitResult = (celsius *
                conversionNumerator /
                conversionDenominator) +
                freezingPointOffset;

        // Display the result
        System.out.println("The " + celsius +
                " Celsius is " + fahrenheitResult +
                " Fahrenheit");

        input.close();
    }
}
