package l4q2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = input.nextInt();

        long total = 0;
        long term = 0;      // term k is 1+2+...+k, so just keep adding k
        for (int k = 1; k <= n; k++) {
            term += k;
            total += term;
        }
        System.out.println("Sum of the series = " + total);
    }
}
