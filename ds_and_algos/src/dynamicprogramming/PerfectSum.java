package dynamicprogramming;

import java.math.BigInteger;
import java.util.Arrays;

public class PerfectSum {
    public static void main(String[] args) {

        int[]arr = {5, 10, 12, 13, 15, 18};
        int k = 30;
        perfectSum(arr,k);
    }
    private static void perfectSum(int[] arr, int k) {
        System.out.println(countSubsets(arr, k));
    }

    /** Counts subsets of non-negative numbers by index, so either 2 in [2, 2] can make 2. */
    static BigInteger countSubsets(int[] arr, int target) {
        if (target < 0) {
            return BigInteger.ZERO;
        }
        BigInteger[] ways = new BigInteger[target + 1];
        Arrays.fill(ways, BigInteger.ZERO);
        ways[0] = BigInteger.ONE; // The empty subset.
        for (int value : arr) {
            // Work backwards to use each element once. A zero doubles every count.
            for (int sum = target; sum >= value; sum--) {
                ways[sum] = ways[sum].add(ways[sum - value]);
            }
        }
        return ways[target];
    }


}
