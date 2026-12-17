package arrays;


import java.util.Arrays;

public class MissingNumbers {

    public static void main(String[] args) {

        int[] arr  = {11, 4, 11, 7, 13, 4, 12, 11, 10, 14};
        int[] brr = {11, 4, 11, 7, 3, 7, 10, 13, 4, 8, 12, 11, 10, 14, 12};

        System.out.println(Arrays.toString(missingNumbers(arr,brr)));
    }

    static int[] missingNumbers(int[] arr, int[] arr2){

        Arrays.sort(arr);
        Arrays.sort(arr2);

        int[] a = new int[arr2.length];

        int i = 0;
        int count = 0;
        // Match occurrences one by one; any unmatched tail in arr2 is also missing.
        for (int value : arr2) {
            while (i < arr.length && arr[i] < value) {
                i++;
            }
            if (i < arr.length && arr[i] == value) {
                i++;
            } else if (count == 0 || a[count - 1] != value) {
                a[count++] = value;
            }
        }
        return Arrays.copyOf(a, count);
    }
}
