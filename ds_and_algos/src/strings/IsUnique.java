package strings;

import java.util.HashSet;
import java.util.Set;

/**
 * Check if x-ters in a String are unique
 */
public class IsUnique {
    public static void main(String[] args) {
        String s = "ZABCDABCDZ";
        System.out.println(isUnique(s));
    }
    static boolean isUnique(String s) {
        // Start empty; add returns false only when this character was already seen.
        Set<Character> seen = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            if (!seen.add(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
