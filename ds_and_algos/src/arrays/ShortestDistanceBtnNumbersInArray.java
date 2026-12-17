package arrays;


public class ShortestDistanceBtnNumbersInArray {

    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        // Distance counts positions, not distinct values: two qualifying 5s count twice.
        return new DistanceBtnArrays().findTheDistanceValue(arr1, arr2, d);
    }
}
