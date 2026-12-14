package l4q8;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int n = new Random().nextInt(101); // 0..100
        System.out.println("The first " + n + " prime number(s):");

        int found = 0;
        int candidate = 2;
        while (found < n) {
            boolean isPrime = true;
            for (int d = 2; d * d <= candidate; d++) {
                if (candidate % d == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                found++;
                System.out.print(candidate + " ");
                if (found % 10 == 0) {
                    System.out.println();
                }
            }
            candidate++;
        }
        System.out.println();
    }
}
