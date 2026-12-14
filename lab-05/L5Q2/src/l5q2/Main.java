package l5q2;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] numbers = new int[10];
        boolean[] used = new boolean[21]; // used[k] is true once k has been picked

        int count = 0;
        while (count < numbers.length) {
            int k = rand.nextInt(21); // 0..20
            if (!used[k]) {
                used[k] = true;
                numbers[count++] = k;
            }
        }

        System.out.print("10 non-duplicate random integers: ");
        for (int x : numbers) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
