import java.util.Scanner;
import java.util.Arrays;

public class Pract5_ArrayRotation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter rotation steps (K): ");
        int k = sc.nextInt();

        k = k % n;

        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = arr[(i + k) % n];
        }

        System.out.println("Updated Shelf: " + Arrays.toString(result));

        sc.close();
    }
}