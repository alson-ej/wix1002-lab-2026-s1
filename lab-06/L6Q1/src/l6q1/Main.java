package l6q1;

public class Main {
    public static void main(String[] args) {
        System.out.println(" n | T(n)");
        System.out.println("---+-----");
        for (int k = 1; k <= 20; k++) {
            System.out.printf("%2d | %d%n", k, getTriangular(k));
        }
    }

    // T(n) = 1 + 2 + ... + n, added up with a loop
    public static int getTriangular(int n) {
        int t = 0;
        int i = n;
        while (i > 0) {
            t += i;
            i--;
        }
        return t;
    }
}
