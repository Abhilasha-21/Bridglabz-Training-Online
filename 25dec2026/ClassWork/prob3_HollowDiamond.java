public class prob3_HollowDiamond {
    public static void main(String[] args) {

        int halfHeight = 4;

        for (int i = 1; i <= halfHeight; i++) {

            for (int j = 1; j <= halfHeight - i; j++) {
                System.out.print(" ");
            }

            System.out.print("*");

            if (i > 1) {

                for (int j = 1; j <= 2 * i - 3; j++) {
                    System.out.print(" ");
                }

                System.out.print("*");
            }

            System.out.println();
        }

        for (int i = halfHeight - 1; i >= 1; i--) {

            for (int j = 1; j <= halfHeight - i; j++) {
                System.out.print(" ");
            }

            System.out.print("*");

            if (i > 1) {

                for (int j = 1; j <= 2 * i - 3; j++) {
                    System.out.print(" ");
                }

                System.out.print("*");
            }

            System.out.println();
        }
    }
}
