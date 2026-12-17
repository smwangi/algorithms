package searching;

/**
 * Search an element in a sorted and rotated array with duplicates
 *
 * Search a rotated sorted array in O(log n) typical time. Equal values can force O(n) work.
 * Note: Print the index where the key exists. In case of multiple answer print any of them
 *
 * Examples:
 *
 * Input: arr[] = {3, 3, 3, 1, 2, 3}, key = 3
 * Output: 0
 * arr[0] = 3
 *
 * Input: arr[] = {3, 3, 3, 1, 2, 3}, key = 11
 * Output: -1
 * 11 is not present in the given array.
 *
 * Approach: The idea is the same as the previous one without duplicates.
 * The only difference is that due to the existence of duplicates, arr[low] == arr[mid] could be possible,
 * the first half could be out of order (i.e. not in the ascending order, e.g. {3, 1, 2, 3, 3, 3, 3})
 * and we have to deal this case separately.
 * In that case, it is guaranteed that arr[high] also equal to arr[mid],
 * so the condition arr[mid] == arr[low] == arr[high] can be checked before the original logic,
 * and if so then move left and right both towards the middle by 1 and repeat.
 *
 *
 */
public class SearchRotatedArr {
    public static void main(String[] args) {
        int arr[] ={3, 3, 1, 2, 3, 3};
        int n = arr.length;
        int key = 3;
    
        System.out.println(search(arr, 0, n - 1, key));
    }
    // Function to return the index of the
    // key in arr[l..h] if the key is present
    // otherwise return -1
    static int search(int[] arr, int l, int h, int key) {
        while (l <= h) {
            int mid = l + (h - l) / 2;
            if (arr[mid] == key) {
                return mid;
            }
            // Equal ends hide the pivot. Both are known misses, so discard them without recursion.
            if (arr[l] == arr[mid] && arr[h] == arr[mid]) {
                l++;
                h--;
            } else if (arr[l] <= arr[mid]) {
                if (arr[l] <= key && key < arr[mid]) {
                    h = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else if (arr[mid] < key && key <= arr[h]) {
                l = mid + 1;
            } else {
                h = mid - 1;
            }
        }
        return -1;
    }
}
