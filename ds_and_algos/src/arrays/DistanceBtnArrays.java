package arrays;

/**
 * Given two integer arrays arr1 and arr2, and the integer d, return the distance value between the two arrays.
 *
 * The distance value is defined as the number of elements arr1[i] such that there is not any element
 * arr2[j] where |arr1[i]-arr2[j]| <= d.
 */
public class DistanceBtnArrays {

    public int findTheDistanceValue(int[] arr1, int[] arr2,int d){
        int distance = 0;

        for (int i =0; i< arr1.length; i++){

            // Count this occurrence only if no value disqualifies it, even when arr2 is empty.
            boolean far = true;
            for (int value : arr2) {
                if (Math.abs((long) arr1[i] - value) <= d) {
                    far = false;
                    break;
                }
            }
            if (far) {
                distance++;
            }
        }

        return distance;
    }
}
