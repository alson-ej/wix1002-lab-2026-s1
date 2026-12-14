package l5q6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the number of row of Pascal Triangle to generate: ");
        int size = keyboard.nextInt();

        int[][] tri = new int[size][size];
        for (int row = 0; row < size; row++) {
            // each value is the binomial coefficient C(row, col), built from the previous one
            int value = 1;
            for (int col = 0; col <= row; col++) {
                tri[row][col] = value;
                value = value * (row - col) / (col + 1);
            }
        }

        System.out.println("The Pascal Triangle with " + size + " row(s)");
        for (int row = 0; row < size; row++) {
            StringBuilder sb = new StringBuilder();
            for (int col = 0; col < size; col++) {
                sb.append(tri[row][col]).append('\t');
            }
            System.out.println(sb.toString().trim());
        }
    }
}
