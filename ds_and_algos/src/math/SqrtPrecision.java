package math;

/**
 * Given a positive number n and precision p, find the square root of number upto p decimal places using binary search.
 * Note : Prerequisite : Binary search
 * Examples:
 *
 *
 * Input : number = 50, precision = 3
 * Output : 7.071
 *
 * Input : number = 10, precision = 4
 * Output : 3.1622
 *
 * Approach :
 * 1) As the square root of number lies in range 0 <= squareRoot <= number, therefore, initialize start and end as : start = 0, end = number.
 * 2) Compare the square of mid integer with the given number. If it is equal to the number, then we found our integral part, else look for the same in left or right side depending upon the scenario.
 * 3) Once we are done with finding the integral part, start computing the fractional part.
 * 4) Initialize the increment variable by 0.1 and iteratively compute the fractional part upto p places. For each iteration, increment changes to 1/10th of it’s previous value.
 * 5) Finally return the answer computed.
 */
public class SqrtPrecision {
    public static void main(String[] args) {
        int number = 12, precision = 0;
        System.out.println(squareRoot(number, precision));
    }
    static float squareRoot(int number, int precision) {
        double ans = SquareRoot.floorSqrt(number);
        double increment = 0.1;
        for (int i = 0; i < precision; i++) {
            // At high precision the next step can round back to ans. Stop instead of looping forever.
            if (ans * ans == number || ans + increment == ans) {
                break;
            }
            for (int digit = 9; digit > 0; digit--) {
                double candidate = ans + digit * increment;
                if (candidate * candidate <= number) {
                    ans = candidate;
                    break;
                }
            }
            increment /= 10;
        }
        return (float) ans;
    }
}
