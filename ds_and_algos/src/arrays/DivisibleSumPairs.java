package arrays;


public class DivisibleSumPairs {
    public static void main(String[] args) {
        int[]ar = {1,3,2,6,1,2};
        int n = ar.length;
        int k = 3;
        System.out.println(divisibleSumPairs(n,k,ar));
    }
    static int divisibleSumPairs(int n, int k, int[] ar) {
        int counter = 0;

        for(int i = 0; i < n;i++){
            for (int j = i+1; j< n;j++){

                // Take the remainder of the actual sum, not a wrapped int.
                if (((long) ar[i] + ar[j]) % k == 0) {
                    counter++;
                }
            }
        }
        return counter;
    }
}
