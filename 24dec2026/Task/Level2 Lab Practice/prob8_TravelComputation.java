import java.util.Scanner;

// Program to calculate total travel distance and time

class prob8_TravelComputation {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Accept traveler's name
        System.out.print("Enter traveler's name: ");
        String name = input.nextLine();

        // Accept city details
        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        // Accept distances in miles
        System.out.print("Enter distance from starting city to via city in miles: ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter distance from via city to destination in miles: ");
        double distanceViaToFinalCity = input.nextDouble();

        // Accept travel time for first journey
        System.out.print("Enter hours for first journey: ");
        int hoursFromToVia = input.nextInt();

        System.out.print("Enter minutes for first journey: ");
        int minutesFromToVia = input.nextInt();

        // Accept travel time for second journey
        System.out.print("Enter hours for second journey: ");
        int hoursViaToFinalCity = input.nextInt();

        System.out.print("Enter minutes for second journey: ");
        int minutesViaToFinalCity = input.nextInt();

        // Convert first journey time into minutes
        int timeFromToVia = hoursFromToVia * 60 +
                minutesFromToVia;

        // Convert second journey time into minutes
        int timeViaToFinalCity = hoursViaToFinalCity * 60 +
                minutesViaToFinalCity;

        // Calculate total distance
        double totalDistance = distanceFromToVia +
                distanceViaToFinalCity;

        // Calculate total time in minutes
        int totalTime = timeFromToVia + timeViaToFinalCity;

        // Convert total minutes into hours and minutes
        int totalHours = totalTime / 60;
        int remainingMinutes = totalTime % 60;

        // Display travel details
        System.out.println("The Total Distance travelled by " + name +
                " from " + fromCity + " to " + toCity +
                " via " + viaCity + " is " + totalDistance +
                " miles and the Total Time taken is " +
                totalHours + " hours and " +
                remainingMinutes + " minutes");

        input.close();
    }
}
