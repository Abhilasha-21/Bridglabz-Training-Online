import java.util.Scanner;
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius - 32) * 5 / 9;

        System.out.println("The temperature in Fahrenheit is: " + fahrenheit);

        sc.close();
    }
}

