package l7q4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the text file name (e.g. input.txt): ");
        String fileName = keyboard.nextLine().trim();

        int chars = 0, words = 0, lines = 0;
        try (Scanner in = new Scanner(new File(fileName))) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                lines++;
                chars += line.length();
                if (!line.isEmpty()) {
                    // words are separated by one space
                    words += line.split(" ").length;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return;
        }

        System.out.println("Number of characters: " + chars);
        System.out.println("Number of words     : " + words);
        System.out.println("Number of lines     : " + lines);
    }
}
