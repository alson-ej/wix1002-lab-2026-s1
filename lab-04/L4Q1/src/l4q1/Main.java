package l4q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = Math.abs(input.nextInt());

        System.out.print("The factors are: ");
        boolean first = true;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print(i);
                first = false;
            }
        }
        System.out.println();
    }
}
