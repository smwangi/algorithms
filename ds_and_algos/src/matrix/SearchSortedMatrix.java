package matrix;

/**
 * Each row is sorted and the next row starts at or above the previous row's last value.
 * Reading across the rows therefore gives one sorted sequence. Binary search takes
 * O(log(rows * columns)) time without copying any cells.
 */
public class SearchSortedMatrix {
    public static void main(String[] args) {
        int[][] matrix = {
            {0, 6, 8, 9, 11},
            {20, 22, 28, 29, 31},
            {36, 38, 50, 61, 63},
            {64, 66, 100, 122, 128}
        };
        sortedMatrixSearch(matrix, matrix.length, matrix[0].length, 8);
    }

    static void sortedMatrixSearch(int[][] matrix, int rows, int cols, int target) {
        int[] position = findPosition(matrix, rows, cols, target);
        if (position.length == 0) {
            System.out.println(-1);
        } else {
            System.out.println("Found at (" + position[0] + ", " + position[1] + ")");
        }
    }

    /** Returns the zero-based row and column, or an empty array when the target is absent. */
    static int[] findPosition(int[][] matrix, int rows, int cols, int target) {
        long low = 0;
        long high = (long) rows * cols - 1;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            // For example, index 7 in a four-column matrix is row 1, column 3.
            int row = (int) (mid / cols);
            int col = (int) (mid % cols);
            int value = matrix[row][col];
            if (value == target) {
                return new int[] {row, col};
            }
            if (value < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return new int[0];
    }
}
