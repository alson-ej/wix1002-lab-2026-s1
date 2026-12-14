package l7q1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "coursename.dat";

    public static void main(String[] args) {
        String[][] table = {
            {"WXES1116", "Programming I"},
            {"WXES1115", "Data Structure"},
            {"WXES1110", "Operating System"},
            {"WXES1112", "Computing Mathematics I"}
        };

        // 1. store the table in a binary file
        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeInt(table.length); // record count first, so reading knows when to stop
            for (String[] course : table) {
                out.writeUTF(course[0]);
                out.writeUTF(course[1]);
            }
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
            return;
        }

        // 2. look up a course code in the file
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a course code: ");
        String target = input.nextLine().trim();

        String found = null;
        try (DataInputStream in = new DataInputStream(new FileInputStream(FILE_NAME))) {
            int records = in.readInt();
            for (int r = 0; r < records && found == null; r++) {
                String code = in.readUTF();
                String name = in.readUTF();
                if (code.equalsIgnoreCase(target)) {
                    found = name;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        if (found != null) {
            System.out.println(target.toUpperCase() + " : " + found);
        } else {
            System.out.println("Course code " + target + " not found.");
        }
    }
}
