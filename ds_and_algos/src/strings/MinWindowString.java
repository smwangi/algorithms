package strings;

import java.util.HashMap;
import java.util.Map;

/**
 * Min Window Substring
 * Have the function MinWindowSubstring(strArr) take the array of strings stored in strArr, which will contain only two strings,
 * the first parameter being the string N and the second parameter being a string K of some characters,
 * and your goal is to determine the smallest substring of N that contains all the characters in K.
 * For example: if strArr is ["aaabaaddae", "aed"] then the smallest substring of N that contains the characters a, e, and d is "dae"
 * located at the end of the string. So for this example your program should return the string dae.
 *
 * Another example: if strArr is ["aabdccdbcacd", "aad"] then the smallest substring of N that contains all the characters in K is "aabd" which is located at the beginning of the string. Both parameters will be strings ranging in length
 * from 1 to 50 characters and all of K's characters will exist somewhere in the string N. Both strings will only contain lowercase
 * alphabetic characters.
 *
 * Examples
 * Input: new String[] {"ahffaksfajeeubsne", "jefaa"}
 * Output: aksfaje
 * Input: new String[] {"aaffhkksemckelloe", "fhea"}
 * Output: affhkkse
 * Tags
 */

public class MinWindowString {
    
    public static void main(String[] args) {
    
    }
    //how to a solution for the minimum window substring that has a linear time complexity by using the two-pointer
    // sliding window approach and hash tables.
    static String minWindowString(String s, String t) {
        if (s.isEmpty() || t.isEmpty()) {
            return "";
        }

        Map<Character, Integer> charsInT = new HashMap<>();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            charsInT.put(c, charsInT.getOrDefault(c, 0) + 1);
        }
        // Positive counts are still needed; negative counts are spare copies.
        // Count every missing letter, so "aad" needs two 'a's, not just one.
        int missing = t.length();
        int left = 0;
        int bestStart = 0;
        int bestLength = Integer.MAX_VALUE;
        for (int right = 0; right < s.length(); right++) {
            char added = s.charAt(right);
            int needed = charsInT.getOrDefault(added, 0);
            if (needed > 0) {
                missing--;
            }
            charsInT.put(added, needed - 1);

            // Shrink while the window still covers all of t.
            while (missing == 0) {
                int length = right - left + 1;
                if (length < bestLength) {
                    bestStart = left;
                    bestLength = length;
                }
                char removed = s.charAt(left++);
                int remaining = charsInT.get(removed) + 1;
                charsInT.put(removed, remaining);
                if (remaining > 0) {
                    missing++;
                }
            }
        }
        if (bestLength == Integer.MAX_VALUE) {
            return "";
        }
        return s.substring(bestStart, bestStart + bestLength);
    }
}
