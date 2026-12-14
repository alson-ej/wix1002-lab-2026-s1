package l2q2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Price of the car (RM): ");
        double price = input.nextDouble();
        System.out.print("Down payment (RM): ");
        double downPayment = input.nextDouble();
        System.out.print("Interest rate (%): ");
        double rate = input.nextDouble();
        System.out.print("Loan duration (years): ");
        int years = input.nextInt();

        double monthly = (price - downPayment) * (1 + rate * years / 100) / (years * 12);
        System.out.printf("Monthly payment: RM %.2f%n", monthly);
    }
}
