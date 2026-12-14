package l5q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter N (number of students): ");
        int total = keyboard.nextInt();
        while (total < 1) {
            System.out.print("N must be 1 or more, try again: ");
            total = keyboard.nextInt();
        }

        int[] mark = new int[total];
        for (int k = 0; k < total; k++) {
            mark[k] = (int) (Math.random() * 101); // 0 to 100
        }

        int maxIdx = 0, minIdx = 0;
        double sum = 0;
        System.out.println("\nStudent  Score");
        for (int k = 0; k < total; k++) {
            System.out.printf("%7d  %5d%n", k + 1, mark[k]);
            if (mark[k] > mark[maxIdx]) maxIdx = k;
            if (mark[k] < mark[minIdx]) minIdx = k;
            sum += mark[k];
        }

        System.out.println("\nHighest : " + mark[maxIdx] + " (student " + (maxIdx + 1) + ")");
        System.out.println("Lowest  : " + mark[minIdx] + " (student " + (minIdx + 1) + ")");
        System.out.printf("Average : %.2f%n", sum / total);
    }
}
