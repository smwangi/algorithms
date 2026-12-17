package sorting;

import java.util.Arrays;

/**
 * Sort an almost sorted array where only two elements are swapped
 * Given an almost sorted array where only two elements are swapped, how to sort the array efficiently?
 * Examples :
 *
 * Input:  arr[] = {10, 20, 60, 40, 50, 30}
 * // 30 and 60 are swapped
 * Output: arr[] = {10, 20, 30, 40, 50, 60}
 *
 * Input:  arr[] = {10, 20, 40, 30, 50, 60}
 * // 30 and 40 are swapped
 * Output: arr[] = {10, 20, 30, 40, 50, 60}
 *
 * Input:   arr[] = {1, 5, 3}
 * // 3 and 5 are swapped
 * Output:  arr[] = {1, 3, 5}
 *
 * Find the first and last drops in value. Equal neighbors can hide the actual swap positions.
 */
public class SortAlmostSortedArray {
    public static void main(String[] args) {
        int arr[] = {10, 30, 20, 40, 50, 60, 70};
        int n = arr.length;
        sortByOneSwap(arr, n);
        System.out.println(Arrays.toString(arr));
    }
    static void sortByOneSwap(int[] arr, int n) {
        int left = -1;
        int right = -1;
        for (int i = 1; i < n; i++) {
            if (arr[i] < arr[i - 1]) {
                if (left == -1) {
                    left = i - 1;
                }
                right = i;
            }
        }
        if (left == -1) {
            return;
        }
        // For [2, 2, 1] we must swap the outer pair, not just the last two values.
        while (left > 0 && arr[left - 1] == arr[left]) {
            left--;
        }
        while (right + 1 < n && arr[right + 1] == arr[right]) {
            right++;
        }
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }
}
