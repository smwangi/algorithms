package arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * Time Complexity: O(n)
 *
 * Space Complexity: O(n)
 */
public class RemoveArrayDuplicates {
    public static void main(String[] args) {
    
        int[] arr = {18, 18, 25, 25, 25, 28, 28, 29};
        System.out.println(removeDuplicatesUnSortedArr(arr));
    }
    
    static int removeDuplicatesUnSortedArr(int[] arr) {
        Set<Integer> seen = new HashSet<>();
        int j = 0;
        // In an unsorted array duplicates may be far apart. Keep the first occurrence.
        for (int value : arr) {
            if (seen.add(value)) {
                arr[j++] = value;
            }
        }
        return j;
    }
}
