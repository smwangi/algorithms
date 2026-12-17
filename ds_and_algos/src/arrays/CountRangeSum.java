package arrays;

/**
 * Given an integer array nums, return the number of range sums that lie in [lower, upper] inclusive.
 * Range sum S(i, j) is defined as the sum of the elements in nums between indices i and j (i ≤ j), inclusive.
 *
 * Note:
 * A naive algorithm of O(n2) is trivial. You MUST do better than that.
 *
 * Example:
 *
 * Input: nums = [-2,5,-1], lower = -2, upper = 2,
 * Output: 3
 * Explanation: The three ranges are : [0,0], [2,2], [0,2] and their respective sums are: -2, -1, 2.
 */
public class CountRangeSum {

    public static void main(String[] args) {
        int[] nums = {-2,5,-1};
        int lower = -2, upper = 2;
        System.out.println(countRangeSum(nums, lower, upper));
    }

    public static int countRangeSum(int[] nums, int lower, int upper) {

        if (lower > upper) {
            return 0;
        }
        // prefix[j] - prefix[i] is the sum from i through j - 1, including i = 0.
        long[] prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        // Even a zero-filled array has n * (n + 1) / 2 matching ranges when zero is allowed.
        return Math.toIntExact(countAndSort(prefix, new long[prefix.length], 0, prefix.length, lower, upper));
    }

    // Count pairs within each half before sorting it, then count pairs crossing the split.
    private static long countAndSort(long[] prefix, long[] buffer, int start, int end, int lower, int upper) {
        if (end - start < 2) {
            return 0;
        }
        int mid = start + (end - start) / 2;
        long count = countAndSort(prefix, buffer, start, mid, lower, upper)
                + countAndSort(prefix, buffer, mid, end, lower, upper);

        // Both halves are sorted, so both ends of the valid range only move right.
        int first = mid;
        int pastLast = mid;
        for (int i = start; i < mid; i++) {
            while (first < end && prefix[first] - prefix[i] < lower) {
                first++;
            }
            while (pastLast < end && prefix[pastLast] - prefix[i] <= upper) {
                pastLast++;
            }
            count += pastLast - first;
        }

        int left = start;
        int right = mid;
        for (int i = start; i < end; i++) {
            if (right == end || (left < mid && prefix[left] <= prefix[right])) {
                buffer[i] = prefix[left++];
            } else {
                buffer[i] = prefix[right++];
            }
        }
        System.arraycopy(buffer, start, prefix, start, end - start);
        return count;
    }
}
