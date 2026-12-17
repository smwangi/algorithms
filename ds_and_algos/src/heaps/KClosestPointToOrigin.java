package heaps;


import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

/**
 *
 * We have a list of points on the plane.  Find the K closest points to the origin (0, 0).
 *
 * (Here, the distance between two points on a plane is the Euclidean distance.)
 *
 * You may return the answer in any order.  The answer is guaranteed to be unique (except for the order that it is in.)
 *
 * Example 1:
 *
 * Input: points = [[1,3],[-2,2]], K = 1
 * Output: [[-2,2]]
 * Explanation:
 * The distance between (1, 3) and the origin is sqrt(10).
 * The distance between (-2, 2) and the origin is sqrt(8).
 * Since sqrt(8) < sqrt(10), (-2, 2) is closer to the origin.
 * We only want the closest K = 1 points from the origin, so the answer is just [[-2,2]].
 *
 * Example 2:
 *
 * Input: points = [[3,3],[5,-1],[-2,4]], K = 2
 * Output: [[3,3],[-2,4]]
 * (The answer [[-2,4],[3,3]] would also be accepted.)
 */
public class KClosestPointToOrigin {

    public static void main(String[] args) {
        int[][] points = {{3,3},{5,-1},{-2,4}};////{{1,3},{-2,2}};
        int k = 2;
        printClosestPoints(points,k);
        KClosestPointToOrigin closestPointToOrigin = new KClosestPointToOrigin();
        closestPointToOrigin.kClosest(points,k);
    }

    static void printClosestPoints(int[][] points, int k) {
        // Queue the points themselves so repeated coordinates each get a place.
        PriorityQueue<int[]> queue = new PriorityQueue<>(KClosestPointToOrigin::compareDistance);
        Collections.addAll(queue, points);
        int[][] result = new int[k][];
        for (int i = 0; i < k; i++) {
            result[i] = queue.remove();
        }
        System.out.println(Arrays.deepToString(result));
    }

    public int[][] kClosest(int[][] points, int K) {
        // Take exactly K rows, even when several points share the cutoff distance.
        int[][] sorted = points.clone();
        Arrays.sort(sorted, KClosestPointToOrigin::compareDistance);
        return Arrays.copyOf(sorted, K);
    }

    private static int compareDistance(int[] a, int[] b) {
        // Two MIN_VALUE coordinates give 2^63, one beyond the largest signed long.
        return Long.compareUnsigned(squaredDistance(a), squaredDistance(b));
    }

    private static long squaredDistance(int[] point) {
        long x = point[0];
        long y = point[1];
        return x * x + y * y;
    }

    /** Returns the squared distance, throwing if it does not fit in an int. */
    public int dist(int[] point) {
        return Math.toIntExact(squaredDistance(point));
    }
}
