package l2q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Temperature (F): ");
        double f = keyboard.nextDouble();

        final double FREEZING_F = 32;
        final double RATIO = 1.8;
        double c = (f - FREEZING_F) / RATIO;

        System.out.println(f + " degree Fahrenheit is " + String.format("%.2f", c) + " degree Celsius");
    }
}
