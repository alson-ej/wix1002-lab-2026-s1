package l3q1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter two integer number: ");
        int x = input.nextInt();
        int y = input.nextInt();
        System.out.print("Enter the operand: ");
        char op = input.next().charAt(0);

        switch (op) {
            case '+':
                System.out.println(x + " + " + y + " = " + (x + y));
                break;
            case '-':
                System.out.println(x + " - " + y + " = " + (x - y));
                break;
            case '*':
                System.out.println(x + " * " + y + " = " + (x * y));
                break;
            case '/':
                if (y == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    System.out.println(x + " / " + y + " = " + (x / y));
                }
                break;
            case '%':
                if (y == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {
                    System.out.println(x + " % " + y + " = " + (x % y));
                }
                break;
            default:
                System.out.println("Unknown operand: " + op);
        }
    }
}
