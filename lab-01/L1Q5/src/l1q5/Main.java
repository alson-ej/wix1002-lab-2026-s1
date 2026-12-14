package l1q5;

/**
 * NetBeans Debugger practice.
 * 1. Click the line number of the "total += ..." line to set a breakpoint.
 * 2. Choose Debug > Debug Project (Ctrl+F5).
 * 3. Use Step Over (F8) and watch "i", "price" and "total" in the Variables window.
 * 4. You will see the loop stops one item early: the bug is "i < prices.length - 1".
 *    Change it to "i < prices.length" and run again. The total should be 31.50.
 */
public class Main {
    public static void main(String[] args) {
        double[] prices = {4.50, 12.00, 7.25, 7.75};

        double total = 0;
        for (int i = 0; i < prices.length - 1; i++) { // bug left in on purpose for debugging
            double price = prices[i];
            total += price;
        }

        System.out.printf("Number of items: %d%n", prices.length);
        System.out.printf("Total price    : RM %.2f%n", total);
    }
}
