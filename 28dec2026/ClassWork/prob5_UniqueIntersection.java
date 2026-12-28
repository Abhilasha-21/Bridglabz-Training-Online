import java.util.ArrayList;

public class prob5_UniqueIntersection {
    public static void main(String[] args) {

        int[] shelfA = {10, 20, 20, 30, 50};

        int[] shelfB = {20, 30, 30, 40, 50};

        ArrayList<Integer> sharedCodes = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < shelfA.length && j < shelfB.length) {
            if (shelfA[i] == shelfB[j]) {

                if (sharedCodes.isEmpty() ||
                        sharedCodes.get(sharedCodes.size() - 1) != shelfA[i]) {

                    sharedCodes.add(shelfA[i]);
                }

                int currentValue = shelfA[i];

                while (i < shelfA.length && shelfA[i] == currentValue) {
                    i++;
                }

                while (j < shelfB.length && shelfB[j] == currentValue) {
                    j++;
                }
            }

            else if (shelfA[i] < shelfB[j]) {
                i++;
            }

            else {
                j++;
            }
        }

        System.out.println("Unique Shared Codes: " + sharedCodes);
    }
}
