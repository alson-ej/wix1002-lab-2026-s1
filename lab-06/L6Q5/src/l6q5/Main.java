package l6q5;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        Random gen = new Random();
        int correct = 0;
        int answer = 0;

        do {
            int first = gen.nextInt(13);
            int second = gen.nextInt(13);
            System.out.println("Enter negative number to quit.");
            System.out.print(first + " x " + second + " = ");
            answer = keyboard.nextInt();
            if (answer >= 0 && checkProduct(first, second, answer)) {
                correct++;
            }
        } while (answer >= 0);

        System.out.println("Your Score is " + correct);
    }

    /** true when c is exactly a times b */
    public static boolean checkProduct(int a, int b, int c) {
        return c == a * b;
    }
}
