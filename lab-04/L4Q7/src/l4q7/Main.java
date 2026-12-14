package l4q7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();
        System.out.print("Enter interest in %: ");
        double rate = input.nextDouble();
        System.out.print("Enter total number of month(s): ");
        int months = input.nextInt();

        double r = rate / (12 * 100);   // monthly rate
        double payment = (principal * r) / (1 - Math.pow(1 + r, -months));

        System.out.printf("%-8s%18s%15s%15s%18s%18s%n",
                "Month", "Monthly Payment", "Principal", "Interest", "Unpaid Balance", "Total Interest");

        double totalInterest = 0;
        for (int n = 1; n <= months; n++) {
            double principalDue = payment * Math.pow(1 + r, -(1 + months - n));
            double interestDue = payment - principalDue;
            double balance = interestDue / r - principalDue;
            totalInterest += interestDue;

            System.out.printf("%-8d%18.2f%15.2f%15.2f%18.2f%18.2f%n",
                    n, payment, principalDue, interestDue, Math.abs(balance), totalInterest);
        }
    }
}
