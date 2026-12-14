package l5q4;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int[][] matrix = new int[3][3];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                matrix[r][c] = rand.nextInt(9) + 1;
            }
        }

        System.out.println("3 by 3 Matrix");
        print(matrix);

        // clockwise: the first column (read bottom to top) becomes the first row
        int[][] rotated = new int[3][3];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                rotated[c][2 - r] = matrix[r][c];
            }
        }

        System.out.println("After rotates 90 degrees clockwise");
        print(rotated);
    }

    static void print(int[][] m) {
        for (int[] row : m) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
