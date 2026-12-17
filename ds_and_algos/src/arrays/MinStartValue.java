package arrays;

/**
 *
 Traverse the array and keep summing the elements and keep updating the minValue at each point.
 We set the start value = minValue*(-1) + 1 (Here minValue is the least sum value that we come across at a single point during our traversal.)
 (We add +1 to the start value because the sum should be atleast 1 and not just 0.)

 */
public class MinStartValue {

    public static void main(String[] args) {
        int[] arr = {2,3,5,-5,-1};

        System.out.println(minStartValue(arr));
        System.out.println(minStartVal(arr));
    }

    static int minStartValue(int[] nums){

        long sum = 0;
        long min = 0;

        for(int i=0; i < nums.length;i++){
            sum += nums[i];
            min = Math.min(min, sum);
        }
        return (int) (1 - min);
    }

    static int minStartVal(int[] nums){

        long current = 1, startVal = 1;

        for(int i = 0; i < nums.length; i++){
            current +=nums[i];

            if (current < 1) {
                // Raise the starting value by the whole deficit in one step.
                startVal += 1 - current;
                current = 1;
            }
        }
        return (int) startVal;
    }

    public static int minStartValueA(int[] nums){
        // Prefix sums depend on order: [5, -5] needs 1, but [-5, 5] needs 6.
        return minStartValue(nums);
    }
}
