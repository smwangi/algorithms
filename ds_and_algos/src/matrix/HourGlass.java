package matrix;

public class HourGlass {

    public static void main(String[] args) {

        int[][] arr = {
                {1,1,1,0,0,0},
                {0,1,0,0,0,0},
                {1,1,1,0,0,0},
                {0,0,2,4,4,0},
                {0,0,0,2,0,0},
                {0,0,1,2,4,0},
        };
        System.out.println(hourglassSum(arr));
    }

    static int hourglassSum(int[][] arr) {
        if (arr.length < 3 || arr[0].length < 3) {
            throw new IllegalArgumentException("An hourglass needs at least three rows and columns");
        }
        // Treat each interior cell as the center. Only the top and bottom rows use all three columns.
        long maxSum = Long.MIN_VALUE;
        for (int row = 1; row < arr.length - 1; row++) {
            for (int col = 1; col < arr[0].length - 1; col++) {
                long sum = arr[row][col];
                for (int c = col - 1; c <= col + 1; c++) {
                    sum += (long) arr[row - 1][c] + arr[row + 1][c];
                }
                maxSum = Math.max(maxSum, sum);
            }
        }
        return Math.toIntExact(maxSum);
    }
}
