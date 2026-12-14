package l3q2;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int n = new Random().nextInt(6); // 0..5
        String word;
        switch (n) {
            case 0: word = "zero"; break;
            case 1: word = "one"; break;
            case 2: word = "two"; break;
            case 3: word = "three"; break;
            case 4: word = "four"; break;
            default: word = "five";
        }
        System.out.println(n + " is " + word + ".");
    }
}
