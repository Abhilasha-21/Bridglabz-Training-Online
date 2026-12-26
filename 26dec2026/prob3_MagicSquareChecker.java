public class prob3_MagicSquareChecker {
    public static void main(String[] args) {

        int[][] grid = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}
        };

        int targetSum = 0;

        for (int j = 0; j < 3; j++) {
            targetSum = targetSum + grid[0][j];
        }

        boolean isMagic = true;

        for (int i = 1; i < 3; i++) {

            int rowSum = 0;

            for (int j = 0; j < 3; j++) {
                rowSum = rowSum + grid[i][j];
            }

            if (rowSum != targetSum) {
                isMagic = false;
                break;
            }
        }

        if (isMagic) {

            for (int j = 0; j < 3; j++) {

                int columnSum = 0;

                for (int i = 0; i < 3; i++) {
                    columnSum = columnSum + grid[i][j];
                }

                if (columnSum != targetSum) {
                    isMagic = false;
                    break;
                }
            }
        }

        if (isMagic) {

            int diagonal1 = 0;

            for (int i = 0; i < 3; i++) {
                diagonal1 = diagonal1 + grid[i][i];
            }

            if (diagonal1 != targetSum) {
                isMagic = false;
            }
        }

        if (isMagic) {

            int diagonal2 = 0;

            for (int i = 0; i < 3; i++) {
                diagonal2 = diagonal2 + grid[i][2 - i];
            }

            if (diagonal2 != targetSum) {
                isMagic = false;
            }
        }

        if (isMagic) {
            System.out.println(
                    "Magic Square Check: Valid (Target Sum: " + targetSum + ")"
            );
        } else {
            System.out.println("Magic Square Check: Not Magic");
        }
    }
}
