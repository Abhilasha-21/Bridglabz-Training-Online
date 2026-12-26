import java.util.Scanner;

// Program to calculate number of rounds in a triangular park

class prob9_TriangleParkRounds {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept three sides of triangular park
        System.out.print("Enter first side in meters: ");
        double side1 = input.nextDouble();

        System.out.print("Enter second side in meters: ");
        double side2 = input.nextDouble();

        System.out.print("Enter third side in meters: ");
        double side3 = input.nextDouble();

        // Store total running distance in meters
        double totalDistance = 5000;

        // Calculate perimeter of triangular park
        double perimeter = side1 + side2 + side3;

        // Calculate exact number of rounds
        double exactRounds = totalDistance / perimeter;

        // Calculate complete rounds required
        int totalRounds = (int) Math.ceil(exactRounds);

        // Display the result
        System.out.println("The total number of rounds the athlete " +
                "will run is " + totalRounds +
                " to complete 5 km");

        input.close();
    }
}
