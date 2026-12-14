package l6q4;

public class Main {
    public static void main(String[] args) {
        int[][] pairs = {{24, 8}, {200, 625}};
        for (int[] p : pairs) {
            System.out.println("The GCD of " + p[0] + " and " + p[1] + " is " + euclid(p[0], p[1]));
        }
    }

    // recursive version: gcd(m, 0) = m, otherwise gcd(n, m % n)
    public static int euclid(int m, int n) {
        if (n == 0) {
            return m;
        }
        return euclid(n, m % n);
    }
}
