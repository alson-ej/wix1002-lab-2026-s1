package l6q6;

public class Main {
    public static void main(String[] args) {
        System.out.println("The first 20 palindromic primes:");
        printFirst20(true);

        System.out.println("The first 20 emirps:");
        printFirst20(false);
    }

    private static void printFirst20(boolean palindromic) {
        int count = 0;
        for (int n = 2; count < 20; n++) {
            boolean match = palindromic ? isPalindromicPrime(n) : isEmirp(n);
            if (match) {
                count++;
                System.out.printf("%6d", n);
                if (count % 10 == 0) {
                    System.out.println();
                }
            }
        }
    }

    public static boolean isPalindromicPrime(int n) {
        return isPrime(n) && n == reverse(n);
    }

    /** A prime whose reverse is a different prime. */
    public static boolean isEmirp(int n) {
        return isPrime(n) && isPrime(reverse(n)) && !isPalindromicPrime(n);
    }

    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    public static int reverse(int n) {
        int r = 0;
        while (n > 0) {
            r = r * 10 + n % 10;
            n /= 10;
        }
        return r;
    }
}
