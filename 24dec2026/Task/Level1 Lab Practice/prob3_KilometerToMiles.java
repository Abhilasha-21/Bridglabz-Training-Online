//Program to convert kilometers into miles.

class prob3_KilometerToMiles {
    public static void main(String[] args) {

        // Store distance in kilometers
        double kilometers = 10.8;

        // Store conversion factor
        double kilometersPerMile = 1.6;

        // Calculate distance in miles
        double miles = kilometers / kilometersPerMile;

        // Display the result
        System.out.println("The distance " + kilometers +
                " km in miles is " + miles);
    }
}
