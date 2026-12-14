package l3q6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Radius of circle (centre 0,0): ");
        double r = keyboard.nextDouble();
        System.out.print("Point x: ");
        double px = keyboard.nextDouble();
        System.out.print("Point y: ");
        double py = keyboard.nextDouble();

        // compare squared distance with r squared, so no square root is needed
        double d2 = px * px + py * py;
        String where = d2 < r * r ? "inside" : (d2 == r * r ? "on" : "outside");
        System.out.println("The point (" + px + ", " + py + ") is " + where + " the circle.");
    }
}
