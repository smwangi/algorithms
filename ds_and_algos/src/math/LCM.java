package math;

/**
 * LCM
 * LCM of 2 integers is the smallest positive integer that is perfectly divisible by both numbers without a remainder.
 * By convention the LCM is zero if any input is zero.
 */
public class LCM {

    static int findLcm(int a, int b) {
        return Math.toIntExact(lcmArr(new int[] {a, b}));
    }

    static long lcmArr(int[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("LCM needs at least one number");
        }
        for (int value : arr) {
            if (value == 0) {
                return 0;
            }
        }
        long result = 1;
        for (int value : arr) {
            long magnitude = Math.abs((long) value);
            // Divide out the shared factors before multiplying: lcm(6, 8) = (6 / 2) * 8.
            result = Math.multiplyExact(result / GCD.gcd(result, magnitude), magnitude);
        }
        return result;
    }

}