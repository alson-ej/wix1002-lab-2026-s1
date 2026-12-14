package l5q3;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("How many employees? ");
        int staffCount = keyboard.nextInt();

        Random gen = new Random();
        int[][] workHours = new int[staffCount][7];
        int[] weekly = new int[staffCount];

        // fill in random hours and keep a running weekly total at the same time
        for (int i = 0; i < staffCount; i++) {
            for (int day = 0; day < 7; day++) {
                workHours[i][day] = 1 + gen.nextInt(8);
                weekly[i] += workHours[i][day];
            }
        }

        System.out.println("\n           D1  D2  D3  D4  D5  D6  D7 | Total");
        for (int i = 0; i < staffCount; i++) {
            String line = String.format("Staff %-4d", i + 1);
            for (int h : workHours[i]) {
                line += String.format("%4d", h);
            }
            System.out.println(line + " |" + String.format("%6d", weekly[i]));
        }
    }
}
