package l3q4;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random dice = new Random();

        int p1Roll1 = dice.nextInt(6) + 1;
        int p1Roll2 = dice.nextInt(6) + 1;
        int p2Roll1 = dice.nextInt(6) + 1;
        int p2Roll2 = dice.nextInt(6) + 1;

        int p1Total = p1Roll1 + p1Roll2;
        int p2Total = p2Roll1 + p2Roll2;

        System.out.println("Player 1 rolled " + p1Roll1 + " and " + p1Roll2 + ", total " + p1Total);
        System.out.println("Player 2 rolled " + p2Roll1 + " and " + p2Roll2 + ", total " + p2Total);

        if (p1Total > p2Total) {
            System.out.println("Player 1 wins!");
        } else if (p2Total > p1Total) {
            System.out.println("Player 2 wins!");
        } else {
            System.out.println("It's a draw.");
        }
    }
}
