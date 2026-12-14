package l3q5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Solve  ax + by = e  and  cx + dy = f");
        System.out.print("a b c d e f : ");
        double[] k = new double[6];
        for (int i = 0; i < 6; i++) {
            k[i] = keyboard.nextDouble();
        }
        // k[0]=a k[1]=b k[2]=c k[3]=d k[4]=e k[5]=f
        double denominator = k[0] * k[3] - k[1] * k[2];

        if (denominator == 0) {
            System.out.println("The equation has no solution");
            return;
        }
        double x = (k[4] * k[3] - k[1] * k[5]) / denominator;
        double y = (k[0] * k[5] - k[4] * k[2]) / denominator;
        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }
}
