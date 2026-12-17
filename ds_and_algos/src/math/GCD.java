package math;

/**
 * GCD
 */
public class GCD {

    static int gcdForLoop(int a, int b) {
        long smaller = Math.min(Math.abs((long) a), Math.abs((long) b));
        long larger = Math.max(Math.abs((long) a), Math.abs((long) b));
        if (smaller == 0) {
            return Math.toIntExact(larger);
        }
        // Divisors come in pairs. For 12, checking 2 also lets us check 12 / 2 = 6.
        long gcd = 1;
        for (long i = 1; i * i <= smaller; i++) {
            if (smaller % i == 0) {
                long partner = smaller / i;
                if (larger % partner == 0) {
                    return Math.toIntExact(partner);
                }
                if (larger % i == 0) {
                    gcd = i;
                }
            }
        }
        return Math.toIntExact(gcd);
    }

    static int gcdWhileLoop(int a, int b) {
        return Math.toIntExact(gcd(Math.abs((long) a), Math.abs((long) b)));
    }

    /** For nonnegative inputs, gcd(a, b) = gcd(b, a % b). Each remainder is smaller than b. */
    static long gcd(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}