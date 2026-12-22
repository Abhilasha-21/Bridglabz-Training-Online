public class Pract6_StarPyramid {
    public static void main(String[] args) {

        int n = 4;

        for (int r = 1; r <= n; r++) {

            for (int j = 1; j <= n - r; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= (2 * r - 1); j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}