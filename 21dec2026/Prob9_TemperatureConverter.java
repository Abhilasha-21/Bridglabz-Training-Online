
import java.util.Scanner;

public class Prob9_TemperatureConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double celsius, fahrenheit;

        System.out.print("Enter Temperature in Celsius: ");
        celsius = sc.nextDouble();

        // Convert Celsius to Fahrenheit
        fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        // Check temperature status
        if (celsius >= 37.5) {
            System.out.println("Status : Fever Alert");
        } else {
            System.out.println("Status : Normal Reading");
        }

        // Display output
        System.out.printf("Celsius : %.2f C%n", celsius);
        System.out.printf("Fahrenheit : %.2f F%n", fahrenheit);

        sc.close();
    }
}
