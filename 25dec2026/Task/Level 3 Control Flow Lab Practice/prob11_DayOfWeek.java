class DayOfWeek {
    public static void main(String[] args) {

        // Check whether all three command-line arguments are provided
        if (args.length != 3) {
            System.out.println("Please provide month, day and year");
            return;
        }

        // Get month, day and year from command-line arguments
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Validate month
        if (m < 1 || m > 12) {
            System.out.println("Invalid month");
            return;
        }

        // Calculate year adjustment
        int y0 = y - (14 - m) / 12;

        // Calculate year-based value
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Calculate adjusted month
        int m0 = m + 12 * ((14 - m) / 12) - 2;

        // Calculate day of the week
        int d0 = (d + x + 31 * m0 / 12) % 7;

        // Display corresponding day
        String dayName;

        switch (d0) {
            case 0:
                dayName = "Sunday";
                break;
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            default:
                dayName = "Invalid Day";
        }

        System.out.println("Day of the Week: " + dayName);
        System.out.println("Day Number: " + d0);
    }
}