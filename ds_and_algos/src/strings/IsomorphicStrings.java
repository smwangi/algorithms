package strings;


import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Two String are isomorphic if all occurences of each character in X can be replaced with another
 * character to get Y and vice-versa
 * Consider Strings "ACAB" and "XCXY". They are isomorphic as we can map 'A'->'X' 'B' -> 'Y' and 'C' -> 'C'
 * Mapping from a character to itself is allowed, but no two characters may be replaced by the same character.
 *
 * Given two strings s and t, determine if they are isomorphic.
 *
 * Two strings are isomorphic if the characters in s can be replaced to get t.
 *
 * All occurrences of a character must be replaced with another character while preserving the order of characters.
 * No two characters may map to the same character but a character may map to itself.
 *
 * Example 1:
 *
 * Input: s = "egg", t = "add"
 * Output: true
 *
 * Example 2:
 *
 * Input: s = "foo", t = "bar"
 * Output: false
 *
 * Example 3:
 *
 * Input: s = "paper", t = "title"
 * Output: true
 */
public class IsomorphicStrings {
    public static void main(String[] args) {

        int[]arr = {3,5,6,3,3,5};
        System.out.println(equalIndices(arr));
    }

    static boolean ismorphic(String str1, String str2){

        if(str1.length() != str2.length())
            return false;

        Map<Character,Character> strMap = new HashMap<>();
        Set<Character> mappedChars = new HashSet<>();

        for(int i = 0; i < str1.length();i++){
            char x = str1.charAt(i);
            char y = str2.charAt(i);

            //check if x is seen before
            if(strMap.containsKey(x)){
                //return false if the first occurrence of x is mapped to different character
                if(strMap.get(x) != y)
                    return false;
            }else{//if x is seen for the first time (not mapped yet)
                //return false if y is already mapped to some other character in x
                if(mappedChars.contains(y))
                    return false;

                //map x to y and mark is as mapped
                strMap.put(x,y);
                mappedChars.add(y);
            }

        }
        mappedChars.stream().forEachOrdered(System.out::println);
        return true;
    }

    public static int findDivisibleNum(int k) {
        long multiple = oneZeroMultiple(k, Integer.MAX_VALUE);
        return multiple == 0 ? -1 : (int) multiple;
    }
    static long smallestOneZeroMultiple(int A)
    {
        return oneZeroMultiple(A, Long.MAX_VALUE);
    }

    private static long oneZeroMultiple(int divisor, long limit) {
        // Breadth-first order gives 1, 10, 11, 100, ... so the first match is smallest.
        ArrayDeque<Long> candidates = new ArrayDeque<>();
        candidates.add(1L);
        while (!candidates.isEmpty()) {
            long value = candidates.remove();
            if (value % divisor == 0) {
                return value;
            }
            // Check before multiplying: an overflow could put negative values in the queue.
            if (value <= limit / 10) {
                candidates.add(value * 10);
                if (value * 10 < limit) {
                    candidates.add(value * 10 + 1);
                }
            }
        }
        return 0;
    }

    static int  nonNegNumV(String s){
        if (s == null || s.isEmpty()) {
            return 0;
        }
        // Each set bit needs one subtraction. Each bit below the top bit needs
        // one division by two. A double would lose low bits of large inputs.
        BigInteger number = new BigInteger(s, 2);
        if (number.signum() <= 0) {
            return 0;
        }
        return number.bitCount() + number.bitLength() - 1;
    }

    public static int equalIndices(int[] A) {
        int ans = 0;

        // for each index i and j
        for (int i = 0; i < A.length; i++) {
            for (int j = i + 1; j < A.length; j++) {

                // finding the index with same
                // value but different index.

                if (A[i] == A[j] && i < j) {
                    ans++;
                    System.out.println(i + "," + j);
                }
                System.out.println(i+","+j);
            }
        }
        return ans;
    }

    static int next_number(int num){

        if (num < 10) {
            return -1;
        }
        char[] digits = Integer.toString(num).toCharArray();
        // The non-increasing suffix is already as large as possible.
        int pivot = digits.length - 2;
        while (pivot >= 0 && digits[pivot] >= digits[pivot + 1]) {
            pivot--;
        }
        if (pivot < 0) {
            return -1;
        }
        // Make the smallest possible increase, then minimize the suffix: 1201 -> 1210.
        int successor = digits.length - 1;
        while (digits[successor] <= digits[pivot]) {
            successor--;
        }
        ReverseString.swap(digits, pivot, successor);
        ReverseString.reverse5(digits, pivot + 1, digits.length - 1);
        long next = Long.parseLong(new String(digits));
        return next <= Integer.MAX_VALUE ? (int) next : -1;
    }

    /** Smallest positive int with digit sum n. Throws ArithmeticException if it does not fit. */
    static int smallest(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("A positive number needs a positive digit sum");
        }
        // Fill the cheapest positions first: for 20, put two 9s on the right and 2 on the left.
        int nines = (n - 1) / 9;
        int result = n - 9 * nines;
        for (int i = 0; i < nines; i++) {
            result = Math.addExact(Math.multiplyExact(result, 10), 9);
        }
        return result;
    }
}
