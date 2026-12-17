package interviews;

public class Toptal {
    public static void main(String[] args) {
        System.out.println(solution2("AAAAAAAAAAABXXAAAAAAAAAA", 3));
    }

    /** Count ways to cut the string into three nonempty pieces with equal numbers of 'a'. */
    public static int solution(String s) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a') {
                total++;
            }
        }
        if (total % 3 != 0) {
            return 0;
        }

        int perPiece = total / 3;
        int seen = 0;
        int firstCuts = 0;
        int ways = 0;
        for (int cut = 1; cut < s.length(); cut++) {
            if (s.charAt(cut - 1) == 'a') {
                seen++;
            }
            // Count earlier cuts first. With no 'a', a boundary can play either role, but not both at once.
            if (seen == 2 * perPiece) {
                ways = Math.addExact(ways, firstCuts);
            }
            if (seen == perPiece) {
                firstCuts++;
            }
        }
        return ways;
    }

    /**
     * Delete exactly k consecutive characters and minimize the encoded length.
     * Encode a single A as A and a run of three as 3A. Only runs touching the gap can merge.
     */
    public static int solution2(String s, int k) {
        int n = s.length();
        if (k < 0 || k > n) {
            throw new IllegalArgumentException("Deletion length must be between zero and the string length");
        }
        int[] suffixLength = new int[n + 1];
        int[] firstRun = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            firstRun[i] = 1;
            if (i + 1 < n && s.charAt(i) == s.charAt(i + 1)) {
                firstRun[i] += firstRun[i + 1];
            }
            suffixLength[i] = encodedLength(firstRun[i]) + suffixLength[i + firstRun[i]];
        }

        int best = suffixLength[k];
        int lastRun = 0;
        int completedLength = 0;
        for (int left = 1; left <= n - k; left++) {
            char current = s.charAt(left - 1);
            if (left > 1 && s.charAt(left - 2) != current) {
                completedLength += encodedLength(lastRun);
                lastRun = 0;
            }
            lastRun++;
            // Keep [0, left) and [right, n). For AA|xxx|AA the joined run costs 2 characters, not 4.
            int right = left + k;
            int joined = lastRun;
            if (right < n && current == s.charAt(right)) {
                joined += firstRun[right];
                right += firstRun[right];
            }
            best = Math.min(best, completedLength + encodedLength(joined) + suffixLength[right]);
        }
        return best;
    }

    private static int encodedLength(int count) {
        return count == 1 ? 1 : 1 + Integer.toString(count).length();
    }
}
