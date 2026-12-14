package l4q5;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random dice = new Random();
        int[] score = new int[2];
        int player = 0;

        while (true) {
            int roll;
            do {
                roll = dice.nextInt(6) + 1;
                score[player] += roll;
                System.out.println("Player " + (player + 1) + " rolls " + roll
                        + " -> total " + score[player]);
                if (roll == 6 && score[player] <= 100) {
                    System.out.println("  Rolled a 6, roll again!");
                }
            } while (roll == 6 && score[player] <= 100);

            if (score[player] > 100) {
                System.out.println("Player " + (player + 1) + " wins with " + score[player] + " points!");
                break;
            }
            player = 1 - player; // switch turn
        }
    }
}
