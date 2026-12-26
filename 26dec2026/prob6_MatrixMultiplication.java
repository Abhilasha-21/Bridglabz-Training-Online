public class prob6_MatrixMultiplication {
    public static void main(String[] args) {

        int[][] A = {
                {1, 2},
                {3, 4}
        };

        int[][] B = {
                {5, 6},
                {7, 8}
        };

        int[][] result = new int[2][2];

        for (int i = 0; i < 2; i++) {

            for (int j = 0; j < 2; j++) {

                int sum = 0;

                for (int k = 0; k < 2; k++) {
                    sum = sum + A[i][k] * B[k][j];
                }

                result[i][j] = sum;
            }
        }

        System.out.println("Product Grid:");

        for (int i = 0; i < 2; i++) {

            System.out.print("[");

            for (int j = 0; j < 2; j++) {

                System.out.print(result[i][j]);

                if (j < 1) {
                    System.out.print(", ");
                }
            }

            System.out.println("]");
        }
    }
}
