package l6q2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("How many rows for the shapes? ");
        int size = input.nextInt();
        if (size <= 0) {
            size = 5; // fall back to a sensible default
        }

        System.out.println("Right triangle");
        for (int row = 1; row <= size; row++) {
            multiPrint(row, '*');
            System.out.println();
        }

        System.out.println("\nTriangle");
        for (int row = 1; row <= size; row++) {
            multiPrint(size - row, ' ');
            multiPrint(2 * row - 1, '*');
            System.out.println();
        }

        System.out.println("\nDiamond");
        for (int row = 1; row <= size; row++) {
            multiPrint(size - row, ' ');
            multiPrint(2 * row - 1, '*');
            System.out.println();
        }
        for (int row = size - 1; row >= 1; row--) {
            multiPrint(size - row, ' ');
            multiPrint(2 * row - 1, '*');
            System.out.println();
        }

        System.out.println("\nHollow diamond");
        for (int row = 1; row <= size; row++) {
            hollowRow(size, row);
        }
        for (int row = size - 1; row >= 1; row--) {
            hollowRow(size, row);
        }
    }

    /** Prints n copies of c on the same line. */
    public static void multiPrint(int n, char c) {
        for (int i = 0; i < n; i++) {
            System.out.print(c);
        }
    }

    private static void hollowRow(int size, int row) {
        multiPrint(size - row, ' ');
        System.out.print('*');
        if (row > 1) {
            multiPrint(2 * row - 3, ' ');
            System.out.print('*');
        }
        System.out.println();
    }
}
