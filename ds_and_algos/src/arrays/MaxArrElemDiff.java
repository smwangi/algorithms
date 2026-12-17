package arrays;

/**
 * Find the maximum difference between two array elements that satisfies the given constraints
 * Input:  { 2, 7, 9, 5, 1, 3, 5 }
 *
 * Output: The maximum difference is 7.
 *
 * The pair is (2, 9)
 */
public class MaxArrElemDiff {
    public static void main(String[] args) {
        int[] A = { 2, 7, 9, 5, 1, 3, 5 };
        System.out.println("The maximum difference is " + diff(A));
        System.out.println("The maximum difference is " + diff2(A));
    }
    // Naive function to find the maximum difference between two elements in
    // an array such that the smaller element appears before the larger element
    public static int diff(int[] A)
    {
        long diff = Integer.MIN_VALUE;
        
        for (int i = 0; i < A.length - 1; i++)
        {
            for (int j = i + 1; j < A.length; j++) {
                diff = Math.max(diff, (long) A[j] - A[i]);
            }
        }
        
        return (int) diff;
    }
    /**
     * We can solve this problem in Linear time. The idea is to traverse the array from the right and keep track of the
     * maximum element strictly to the right. Compare before inserting the current element so the
     * same index is never paired with itself, even when every difference is negative.
     *
     */
    // Function to calculate the maximum difference between two elements in an
    // array such that a smaller element appears before a larger element
    public static int diff2(int[] A)
    {
        long diff = Integer.MIN_VALUE;
        int n = A.length;
        if (n < 2) {
            return Integer.MIN_VALUE;
        }
        int max_so_far = A[n-1];
    
        // traverse the array from the right and keep track of the maximum element
        for (int i = n - 2; i >= 0; i--)
        {
            diff = Math.max(diff, (long) max_so_far - A[i]);
            max_so_far = Math.max(max_so_far, A[i]);
        }
    
        // return difference
        return (int) diff;
    }
}
