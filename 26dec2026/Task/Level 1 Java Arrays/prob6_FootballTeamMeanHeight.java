import java.util.Scanner;

class FootballTeamMeanHeight {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define array and variables
        int totalPlayers = 11;
        double[] heights = new double[totalPlayers];
        double totalHeight = 0.0;

        // Get heights of all players in meters
        System.out.println("Enter heights of 11 players in meters:");

        for (int i = 0; i < heights.length; i++) {
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input. Enter a numeric height.");
                input.close();
                return;
            }

            heights[i] = input.nextDouble();

            if (heights[i] <= 0) {
                System.err.println("Height must be greater than zero.");
                input.close();
                return;
            }

            totalHeight = totalHeight + heights[i];
        }

        // Calculate mean height
        double meanHeight = totalHeight / heights.length;

        // Display mean height
        System.out.println("Mean Height of Football Team: " + meanHeight
                + " meters");

        input.close();
    }
}