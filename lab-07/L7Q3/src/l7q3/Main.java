package l7q3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the text file name (e.g. input.txt): ");
        String fileName = keyboard.nextLine().trim();

        try (Scanner in = new Scanner(new File(fileName));
             PrintWriter out = new PrintWriter("reverse.txt")) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                out.println(new StringBuilder(line).reverse());
            }
            System.out.println("Reversed lines saved to reverse.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
