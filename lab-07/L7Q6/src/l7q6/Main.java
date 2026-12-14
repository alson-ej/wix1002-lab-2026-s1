package l7q6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] productId = new String[50];
        String[] productName = new String[50];
        double[] productPrice = new double[50];
        int productCount = 0;

        try (Scanner in = new Scanner(new File("product.txt"))) {
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                productId[productCount] = parts[0];
                productName[productCount] = parts[1];
                // one price in the file is written as "36,79", so rejoin anything after the name
                String price = parts[2];
                if (parts.length > 3) {
                    price = parts[2] + "." + parts[3];
                }
                productPrice[productCount] = Double.parseDouble(price);
                productCount++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("product.txt not found");
            return;
        }

        System.out.printf("%-10s %-22s %8s %14s %12s%n",
                "ProductID", "ProductName", "Quantity", "PricePerUnit", "TotalPrice");

        try (Scanner in = new Scanner(new File("order.txt"))) {
            while (in.hasNextLine()) {
                String line = in.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                String id = parts[1];
                int quantity = Integer.parseInt(parts[2]);

                for (int i = 0; i < productCount; i++) {
                    if (productId[i].equals(id)) {
                        System.out.printf("%-10s %-22s %8d %14.2f %12.2f%n",
                                id, productName[i], quantity, productPrice[i], quantity * productPrice[i]);
                        break;
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("order.txt not found");
        }
    }
}
