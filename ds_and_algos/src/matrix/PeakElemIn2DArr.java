package matrix;

/**
 * Find a peak element in a 2D array
 * An element is a peak element if it is greater than or equal to its four neighbors, left, right, top and bottom.
 * For example neighbors for A[i][j] are A[i-1][j], A[i+1][j], A[i][j-1] and A[i][j+1]. For corner elements,
 * missing neighbors are considered of negative infinite value.
 *
 * Examples:
 *
 * Input : 10 20 15
 *         21 30 14
 *         7  16 32
 * Output : 30
 * 30 is a peak element because all its
 * neighbors are smaller or equal to it.
 * 32 can also be picked as a peak.
 *
 * Input : 10 7
 *         11 17
 * Output : 17
 * Recommended: Please try your approach on {IDE} first, before moving on to the solution.
 *
 *
 * Below are some facts about this problem:
 * 1: A Diagonal adjacent is not considered as neighbor.
 * 2: A peak element is not necessarily the maximal element.
 * 3: More than one such elements can exist.
 * 4: There is always a peak element. We can see this property by creating some matrices using pen and paper.
 *
 * Method 1: (Brute Force)
 * Iterate through all the elements of Matrix and check if it is greater/equal to all its neighbors. If yes, return the element.
 *
 * Time Complexity: O(rows * columns)
 * Auxiliary Space: O(1)
 *
 * Method 2 : (Efficient)
 * This problem is mainly an extension of Find a peak element in 1D array. We apply similar Binary Search based solution here.
 *
 * Consider mid column and find maximum element in it.
 * Let index of mid column be ‘mid’, value of maximum element in mid column be ‘max’ and maximum element be at ‘mat[max_index][mid]’.
 * If max >= A[index][mid-1] & max >= A[index][pick+1], max is a peak, return max.
 * If max < mat[max_index][mid-1], recur for left half of matrix.
 * If max < mat[max_index][mid+1], recur for right half of matrix.
 */
public class PeakElemIn2DArr {
    public static void main(String[] args) {
        int[][] arr = {{ 10, 8, 10, 10 },
                { 14, 13, 12, 11 },
                { 15, 9, 11, 21 },
                { 16, 17, 19, 20 }};
    
        // Number of Columns
        int rows = 4, columns = 4;
        System.out.println(findPeak(arr, rows, columns));
    }
    static int findPeak(int[][] arr, int rows, int cols) {
        if (rows < 1 || cols < 1) {
            throw new IllegalArgumentException("A peak needs a nonempty matrix");
        }
        int left = 0;
        int right = cols - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int row = 0;
            for (int i = 1; i < rows; i++) {
                if (arr[i][mid] > arr[row][mid]) {
                    row = i;
                }
            }
            // The column maximum already beats both vertical neighbors. Follow a larger horizontal one.
            int value = arr[row][mid];
            if (mid > 0 && arr[row][mid - 1] > value) {
                right = mid - 1;
            } else if (mid + 1 < cols && arr[row][mid + 1] > value) {
                left = mid + 1;
            } else {
                return value;
            }
        }
        throw new IllegalStateException("Every nonempty matrix must have a peak");
    }
}
