package l4q3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int count = 0;
        double sum = 0, sumOfSquares = 0;
        double min = Double.MAX_VALUE, max = -Double.MAX_VALUE;

        while (true) {
            System.out.print("Enter a score [negative score to quit]: ");
            double score = input.nextDouble();
            if (score < 0) {
                break;
            }
            count++;
            sum += score;
            sumOfSquares += score * score;
            if (score < min) min = score;
            if (score > max) max = score;
        }

        if (count == 0) {
            System.out.println("No score entered.");
            return;
        }

        double average = sum / count;
        double sd = 0;
        if (count > 1) {
            sd = Math.sqrt((sumOfSquares - sum * sum / count) / (count - 1));
        }

        System.out.printf("Minimum Score: %.0f%n", min);
        System.out.printf("Maximum Score: %.0f%n", max);
        System.out.printf("Average Score: %.2f%n", average);
        System.out.printf("Standard Deviation: %.2f%n", sd);
    }
}
