public class prob4_BalancePoint {
    public static void main(String[] args) {

        int[] weights = {1, 7, 3, 6, 5, 6};

        int totalSum = 0;

        for (int i = 0; i < weights.length; i++) {
            totalSum = totalSum + weights[i];
        }

        int leftSum = 0;

        boolean found = false;

        for (int i = 0; i < weights.length; i++) {

            int currentWeight = weights[i];

            int rightSum = totalSum - leftSum - currentWeight;

            if (leftSum == rightSum) {

                System.out.println(
                        "Balance Point: Slot " + (i + 1)
                                + " (Weight: " + currentWeight + ")"
                );

                found = true;
                break;
            }

            leftSum = leftSum + currentWeight;
        }

        if (!found) {
            System.out.println("No Balance Point");
        }
    }
}
