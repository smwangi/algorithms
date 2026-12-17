package arrays;


/**
 * Given an array nums containing n + 1 integers where each integer is between 1 and n (inclusive),
 * prove that at least one duplicate number must exist. Assume that there is only one duplicate number, find the duplicate one.
 *
 * Example 1:
 *
 * Input: [1,3,4,2,2]
 * Output: 2
 * Example 2:
 *
 * Input: [3,1,3,4,2]
 * Output: 3
 * Note:
 *
 * You must not modify the array (assume the array is read only).
 * You must use only constant, O(1) extra space.
 * Your runtime complexity should be less than O(n2).
 * There is only one duplicate number in the array, but it could be repeated more than once.
 */
public class TheDuplicateNumber {

    public static void main(String[] args) {
        int[] arr = {1,3,4,2,2};
        System.out.println(duplicateNum(arr));
    }


    private static int duplicateNum(int[] arr){
        // Each value points to another index. No value points to index 0, so
        // the first cycle entry has two incoming links and is the duplicate.
        int slow = 0;
        int fast = 0;
        do {
            slow = arr[slow];
            fast = arr[arr[fast]];
        } while (slow != fast);

        // The meeting point is a whole number of laps from the start in slow steps.
        // Walking from both positions at equal speed meets at the cycle entry.
        slow = 0;
        while (slow != fast) {
            slow = arr[slow];
            fast = arr[fast];
        }
        return slow;
    }
}
