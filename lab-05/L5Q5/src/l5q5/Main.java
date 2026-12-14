package l5q5;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] arr = new int[20];
        System.out.println("A list of 20 random integer within 0 to 100");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(101);
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // selection sort, largest value first
        for (int i = 0; i < arr.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            int tmp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = tmp;
        }
        System.out.println("Array in descending order");
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();

        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number to search: ");
        int key = input.nextInt();

        // Linear search
        int linearLoops = 0;
        int linearIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            linearLoops++;
            if (arr[i] == key) {
                linearIndex = i;
                break;
            }
        }
        System.out.println(key + (linearIndex >= 0 ? " found" : " not found"));
        System.out.println("Linear Search - " + linearLoops + " loop(s)");

        // Binary search (array is descending, so the comparisons are flipped)
        int binaryLoops = 0;
        int binaryIndex = -1;
        int low = 0, high = arr.length - 1;
        while (low <= high) {
            binaryLoops++;
            int mid = (low + high) / 2;
            if (arr[mid] == key) {
                binaryIndex = mid;
                break;
            } else if (arr[mid] > key) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println(key + (binaryIndex >= 0 ? " found" : " not found"));
        System.out.println("Binary Search - " + binaryLoops + " loop(s)");
    }
}
