package dynamicprogramming;

/**
 * StaircaseProblem
 */
public class StaircaseProblem {

    public static void main(String[] args) {
        int n= 4;
        int[] arr = {1,3,5};
       System.out.println(get_ways(n, arr));
    }

    static int get_ways(int n, int[] arr) {
        int[] ways = new int[n + 1];
        ways[0] = 1; // One way to stand at the bottom: take no steps.
        for (int height = 1; height <= n; height++) {
            // Each route has exactly one last jump. Count the routes to its starting point.
            for (int jump : arr) {
                if (jump <= height) {
                    ways[height] += ways[height - jump];
                }
            }
        }
        return ways[n];
    }
}