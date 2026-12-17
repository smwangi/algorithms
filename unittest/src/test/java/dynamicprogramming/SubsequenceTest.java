package dynamicprogramming;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SubsequenceTest {
    @Test
    void repeatedValuesDoNotEraseEarlierConsecutiveRuns() {
        assertEquals(3, LongestIncreasingSubsequence.longIncConseqSubSeq(new int[]{1, 2, 2, 3, 5}));
    }

    @Test
    void divisibleChainCanEndWithANegativeMultipleAndZero() {
        LargestDivisibleSubsets solver = new LargestDivisibleSubsets();
        assertEquals(List.of(0, -4, 2), solver.largestDivisibleSubset(new int[]{-4, 0, 2, 3}));
    }
}
