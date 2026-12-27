import java.util.Scanner;

class YoungestTallestFriend {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define friend names and arrays for ages and heights
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        // Get age and height of each friend
        for (int i = 0; i < names.length; i++) {
            System.out.println("\nEnter details for " + names[i]);

            // Validate age
            while (true) {
                System.out.print("Enter age: ");

                if (!input.hasNextInt()) {
                    System.err.println("Invalid age. Enter an integer.");
                    input.next();
                    continue;
                }

                int age = input.nextInt();

                if (age <= 0) {
                    System.err.println("Age must be greater than zero.");
                    continue;
                }

                ages[i] = age;
                break;
            }

            // Validate height
            while (true) {
                System.out.print("Enter height in cm: ");

                if (!input.hasNextDouble()) {
                    System.err.println("Invalid height. Enter a number.");
                    input.next();
                    continue;
                }

                double height = input.nextDouble();

                if (height <= 0) {
                    System.err.println("Height must be greater than zero.");
                    continue;
                }

                heights[i] = height;
                break;
            }
        }

        // Find youngest and tallest friends
        int youngestIndex = 0;
        int tallestIndex = 0;

        for (int i = 1; i < names.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Display results
        System.out.println("\nYoungest Friend: " + names[youngestIndex]);
        System.out.println("Age: " + ages[youngestIndex]);

        System.out.println("\nTallest Friend: " + names[tallestIndex]);
        System.out.println("Height: " + heights[tallestIndex] + " cm");

        input.close();
    }
}