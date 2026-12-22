public class Pract2_PrimeNumber {
    public static void main(String[] args) {

        int count = 0;

        System.out.print("Primes (10-30): ");

        for (int num = 10; num <= 30; num++) {

            boolean isPrime =  true;

            for (int i = 2; i < num; i++) {

                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
                count++;
            }
        }

        System.out.println("\nCount: " + count);
    }
}