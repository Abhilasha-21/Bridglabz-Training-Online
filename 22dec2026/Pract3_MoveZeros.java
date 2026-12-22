import java.util.Arrays;

public class Pract3_MoveZeros {
    public static void main(String[] args) {

        int[] arr = {0, 14, 0, 28, 9, 0, 35};

        int pos = 0;


        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {
                arr[pos] = arr[i];
                pos++;
            }
        }

        for (int i = pos; i < arr.length; i++) {
            arr[i] = 0;
        }

        System.out.println("Compacted Row: " + Arrays.toString(arr));
    }
}