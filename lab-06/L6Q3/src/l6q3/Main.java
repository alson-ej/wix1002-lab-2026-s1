package l6q3;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] numbers = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(100000);
        }

        System.out.print("Original: ");
        printArray(numbers);

        reverseNumbers(numbers);

        System.out.print("Reversed: ");
        printArray(numbers);
    }

    /** Reverses the digits of every number in the array, e.g. 1234 becomes 4321. */
    public static void reverseNumbers(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            int n = arr[i];
            int reversed = 0;
            while (n > 0) {
                reversed = reversed * 10 + n % 10;
                n /= 10;
            }
            arr[i] = reversed;
        }
    }

    private static void printArray(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }
}
