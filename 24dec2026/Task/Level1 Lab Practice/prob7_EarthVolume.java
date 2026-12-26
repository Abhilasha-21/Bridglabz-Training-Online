//Program to calculate the volume of Earth in cubic kilometers and miles.

class prob7_EarthVolume {
    public static void main(String[] args) {

        // Store Earth's radius in kilometers
        double radiusKm = 6378;

        // Store mathematical constants
        double pi = Math.PI;
        double numerator = 4.0;
        double denominator = 3.0;
        double kilometersPerMile = 1.6;

        // Convert radius into miles
        double radiusMiles = radiusKm / kilometersPerMile;

        // Calculate volume in cubic kilometers
        double volumeKm = (numerator / denominator) * pi *
                radiusKm * radiusKm * radiusKm;

        // Calculate volume in cubic miles
        double volumeMiles = (numerator / denominator) * pi *
                radiusMiles * radiusMiles * radiusMiles;

        // Display the result
        System.out.println("The volume of earth in cubic kilometers is " +
                volumeKm + " and cubic miles is " + volumeMiles);
    }
}
