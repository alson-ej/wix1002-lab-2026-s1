package l2q3;

public class Main {
    public static void main(String[] args) {
        // Math.random() gives 0.0 <= x < 1.0, scale it to 10..50
        int first = 10 + (int) (Math.random() * 41);
        int second = 10 + (int) (Math.random() * 41);
        int third = 10 + (int) (Math.random() * 41);

        int total = first + second + third;
        System.out.println("The three numbers are " + first + ", " + second + " and " + third);
        System.out.println("Total   = " + total);
        System.out.println("Average = " + String.format("%.2f", total / 3.0));
    }
}
