import java.util.Scanner;

class CopyTwoDArrayToOneD {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get number of rows and columns
        System.out.print("Enter number of rows: ");

        if (!input.hasNextInt()) {
            System.err.println("Invalid row input.");
            input.close();
            return;
        }

        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");

        if (!input.hasNextInt()) {
            System.err.println("Invalid column input.");
            input.close();
            return;
        }

        int columns = input.nextInt();

        // Validate dimensions
        if (rows <= 0 || columns <= 0) {
            System.err.println("Rows and columns must be positive.");
            input.close();
            return;
        }

        // Create 2D array
        int[][] matrix = new int[rows][columns];

        // Get matrix elements
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {

                if (!input.hasNextInt()) {
                    System.err.println("Invalid matrix element.");
                    input.close();
                    return;
                }

                matrix[i][j] = input.nextInt();
            }
        }

        // Create 1D array to store all matrix elements
        int[] oneDimensionalArray = new int[rows * columns];
        int index = 0;

        // Copy elements from 2D array into 1D array
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                oneDimensionalArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display original 2D array
        System.out.println("Original 2D Array:");

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Display copied 1D array
        System.out.println("Copied 1D Array:");

        for (int i = 0; i < oneDimensionalArray.length; i++) {
            System.out.print(oneDimensionalArray[i] + " ");
        }

        input.close();
    }
}