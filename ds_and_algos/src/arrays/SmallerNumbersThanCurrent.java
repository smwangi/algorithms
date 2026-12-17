package arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SmallerNumbersThanCurrent {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(smallerNumbersThanCurrent(new int[] {8, 1, 2, 2, 3})));
    }

    /** In sorted order, the first index of a value is the number of strictly smaller elements. */
    static int[] smallerNumbersThanCurrent(int[] values) {
        int[] result = values.clone();
        Arrays.sort(result);
        Map<Integer, Integer> firstIndex = new HashMap<>();
        for (int i = 0; i < result.length; i++) {
            firstIndex.putIfAbsent(result[i], i);
        }
        for (int i = 0; i < values.length; i++) {
            result[i] = firstIndex.get(values[i]);
        }
        return result;
    }
}

