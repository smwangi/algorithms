package interviews;

import arrays.FairIndex;

public class MSCodilityFeb172021 {
    public static void main(String[] args) {
        System.out.println(soln(new int[] {4, -1, 0, 3}, new int[] {-2, 5, 0, 3}));
    }

    /** A split is fair when both nonempty halves of both arrays have the same sum. */
    static int soln(int[] a, int[] b) {
        if (a.length != b.length) {
            throw new IllegalArgumentException("The arrays must have the same length");
        }
        return FairIndex.solution(a, b);
    }
}
