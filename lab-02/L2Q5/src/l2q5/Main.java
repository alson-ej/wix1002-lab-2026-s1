package l2q5;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int number = new Random().nextInt(10001); // 0..10000
        System.out.println("Number: " + number);

        // No loops yet in Lab 2, so take the digits out one by one
        int d1 = number / 10000;
        int d2 = number / 1000 % 10;
        int d3 = number / 100 % 10;
        int d4 = number / 10 % 10;
        int d5 = number % 10;

        System.out.println("Sum of digits: " + (d1 + d2 + d3 + d4 + d5));
    }
}
