import java.util.Arrays;

public class prob2_LongestConsecutiveSequence {
    public static void main(String[] args) {

        int[] numbers = {100, 4, 200, 1, 3, 2};

        Arrays.sort(numbers);

        int currentCount = 1;
        int longestCount = 1;

        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] - numbers[i - 1] == 1) {
                currentCount++;
            }

            else if (numbers[i] == numbers[i - 1]) {
                continue;
            }

            else {
                currentCount = 1;
            }

            if (currentCount > longestCount) {
                longestCount = currentCount;
            }
        }

        System.out.println("Longest Consecutive Run Length: " + longestCount);
    }
}
