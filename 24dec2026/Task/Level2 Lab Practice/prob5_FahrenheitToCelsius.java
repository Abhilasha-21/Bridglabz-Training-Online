import java.util.Scanner;

// Program to convert Fahrenheit into Celsius

class prob5_FahrenheitToCelsius {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept temperature in Fahrenheit
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = input.nextDouble();

        // Store conversion values
        double freezingPointOffset = 32.0;
        double conversionNumerator = 5.0;
        double conversionDenominator = 9.0;

        // Calculate temperature in Celsius
        double celsiusResult = (fahrenheit - freezingPointOffset) *
                conversionNumerator /
                conversionDenominator;

        // Display the result
        System.out.println("The " + fahrenheit +
                " Fahrenheit is " + celsiusResult +
                " Celsius");

        input.close();
    }
}
