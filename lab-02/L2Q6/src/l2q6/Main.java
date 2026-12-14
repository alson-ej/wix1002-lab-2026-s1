package l2q6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Weight of water (kg): ");
        double mass = input.nextDouble();
        System.out.print("Initial temperature (C): ");
        double initialTemp = input.nextDouble();
        System.out.print("Final temperature (C): ");
        double finalTemp = input.nextDouble();

        double energy = mass * (finalTemp - initialTemp) * 4184;
        System.out.printf("Energy needed: %.2f joules%n", energy);
    }
}
