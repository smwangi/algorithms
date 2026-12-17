package math;


public class ReverseInteger {

	public static void main(String[] args) {
		
		System.out.println(reverse(-2147483412));
	}
	
    /** Reverse signed decimal digits, returning zero if the result cannot fit in an int. */
    public static int reverse(int x) {
        long reversed = 0;
        while (x != 0) {
            // Java's remainder keeps the sign, so -123 contributes -3, -2, then -1.
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        if (reversed < Integer.MIN_VALUE || reversed > Integer.MAX_VALUE) {
            return 0;
        }
        return (int) reversed;
    }
}
