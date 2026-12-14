package l7q2;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            URL u = URI.create("https://www.fsktm.um.edu.my").toURL();
            URLConnection cnn = u.openConnection();
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);
            PrintWriter out = new PrintWriter("index.htm");

            int lines = 0;
            while (in.hasNextLine()) {
                out.println(in.nextLine());
                lines++;
            }
            in.close();
            out.close();
            System.out.println("Saved " + lines + " line(s) to index.htm");
        } catch (IOException e) {
            System.out.println("IO Error:" + e.getMessage());
        }
    }
}
