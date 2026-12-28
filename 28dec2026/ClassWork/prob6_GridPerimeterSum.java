public class prob6_GridPerimeterSum {
    public static void main(String[] args) {

        int[][] grid = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        int rows = grid.length;

        int columns = grid[0].length;

        int borderSum = 0;
        int interiorSum = 0;

        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {

                if (i == 0 || i == rows - 1 ||
                        j == 0 || j == columns - 1) {

                    borderSum = borderSum + grid[i][j];
                }

                else {

                    interiorSum = interiorSum + grid[i][j];
                }
            }
        }

        System.out.println("Outer Border Sum: " + borderSum);
        System.out.println("Interior Sum: " + interiorSum);
    }
}
