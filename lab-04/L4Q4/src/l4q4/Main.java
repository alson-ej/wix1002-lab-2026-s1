package l4q4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the year: ");
        int year = input.nextInt();
        System.out.print("Enter the first day of the year (0 = Sunday ... 6 = Saturday): ");
        int firstDay = input.nextInt();

        boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        int[] daysInMonth = {31, leap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        String[] names = {"January", "February", "March", "April", "May", "June", "July",
                "August", "September", "October", "November", "December"};

        int startDay = firstDay;   // weekday of the 1st of the current month
        for (int month = 0; month < 12; month++) {
            if (month == 4 || month == 7) { // May and August
                System.out.println();
                System.out.println("        " + names[month] + " " + year);
                System.out.println(" Sun Mon Tue Wed Thu Fri Sat");
                for (int i = 0; i < startDay; i++) {
                    System.out.print("    ");
                }
                for (int day = 1; day <= daysInMonth[month]; day++) {
                    System.out.printf("%4d", day);
                    if ((startDay + day) % 7 == 0) {
                        System.out.println();
                    }
                }
                System.out.println();
            }
            startDay = (startDay + daysInMonth[month]) % 7;
        }
    }
}
