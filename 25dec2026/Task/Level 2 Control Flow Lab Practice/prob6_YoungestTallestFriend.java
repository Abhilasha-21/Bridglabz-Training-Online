import java.util.Scanner;

// Class to find youngest and tallest among three friends
class prob6_YoungestTallestFriend {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declare friend names
        String friend1 = "Amar";
        String friend2 = "Akbar";
        String friend3 = "Anthony";

        // Get ages of all three friends
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();

        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();

        // Get heights of all three friends
        System.out.print("Enter Amar's height: ");
        double amarHeight = input.nextDouble();

        System.out.print("Enter Akbar's height: ");
        double akbarHeight = input.nextDouble();

        System.out.print("Enter Anthony's height: ");
        double anthonyHeight = input.nextDouble();

        // Validate ages and heights
        if (amarAge >= 0 && akbarAge >= 0 && anthonyAge >= 0
                && amarHeight > 0 && akbarHeight > 0
                && anthonyHeight > 0) {

            // Find youngest friend
            String youngestFriend = friend1;
            int youngestAge = amarAge;

            if (akbarAge < youngestAge) {
                youngestAge = akbarAge;
                youngestFriend = friend2;
            }

            if (anthonyAge < youngestAge) {
                youngestAge = anthonyAge;
                youngestFriend = friend3;
            }

            // Find tallest friend
            String tallestFriend = friend1;
            double tallestHeight = amarHeight;

            if (akbarHeight > tallestHeight) {
                tallestHeight = akbarHeight;
                tallestFriend = friend2;
            }

            if (anthonyHeight > tallestHeight) {
                tallestHeight = anthonyHeight;
                tallestFriend = friend3;
            }

            // Display results
            System.out.println("Youngest friend: " + youngestFriend);
            System.out.println("Youngest age: " + youngestAge);

            System.out.println("Tallest friend: " + tallestFriend);
            System.out.println("Tallest height: " + tallestHeight);

        } else {
            System.out.println("Please enter valid ages and heights.");
        }

        input.close();
    }
}