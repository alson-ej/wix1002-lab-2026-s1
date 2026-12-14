package l4q6;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int number = new Random().nextInt(Integer.MAX_VALUE); // non-negative
        System.out.println("Number: " + number);

        int digits = 0;
        int temp = number;
        do {
            digits++;
            temp /= 10;
        } while (temp > 0);

        System.out.println("Number of digits: " + digits);
    }
}
