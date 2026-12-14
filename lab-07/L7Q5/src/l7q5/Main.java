package l7q5;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Main {
    public static void main(String[] args) {
        String[][] people; // each row: name, age, gender

        try {
            ObjectInputStream data = new ObjectInputStream(new FileInputStream("person.dat"));
            int count = data.readInt();
            people = new String[count][3];
            for (int k = 0; k < count; k++) {
                people[k][0] = data.readUTF();
                people[k][1] = String.valueOf(data.readInt());
                people[k][2] = data.readChar() == 'M' ? "Male" : "Female";
            }
            data.close();
        } catch (IOException ex) {
            System.out.println("Could not read person.dat (" + ex.getMessage() + ")");
            return;
        }

        // insertion sort on the name, whole rows move together
        for (int k = 1; k < people.length; k++) {
            String[] current = people[k];
            int j = k - 1;
            while (j >= 0 && people[j][0].compareTo(current[0]) > 0) {
                people[j + 1] = people[j];
                j--;
            }
            people[j + 1] = current;
        }

        System.out.println("No. Name           Age Gender");
        int no = 1;
        for (String[] p : people) {
            System.out.println(String.format("%-3d %-14s %3s %s", no++, p[0], p[1], p[2]));
        }
    }
}
