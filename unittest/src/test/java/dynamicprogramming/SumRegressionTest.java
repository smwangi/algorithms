package dynamicprogramming;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class SumRegressionTest {
    @ParameterizedTest
    @CsvSource({"-3, 2", "-4, 0", "-5, 0", "-2147483648, 0"})
    void checksBothBoundsBeforeIndexingSignedSums(int target, int expected) {
        int[] values = {0, 1, 2};
        assertEquals(expected, TargetSum.findTargetSumWays(values, target));
        assertEquals(expected, TargetSum.findTargetSumWays2(values, target));
    }

    @Test
    void nonNegativeSubsetsCannotReachNegativeTargets() {
        assertFalse(SubsetSum.isSubsetSumDp(new int[]{0, 1}, 2, -1));
        assertEquals(0, new SubsetSum().solve(new ArrayList<>(List.of(0, 1)), -2));
    }

    @Test
    void countsEachIndexAtMostOnceIncludingZeros() {
        assertEquals(BigInteger.valueOf(4), PerfectSum.countSubsets(new int[]{0, 2, 2}, 2));
        assertEquals(BigInteger.ZERO, PerfectSum.countSubsets(new int[]{2}, 4));
        assertEquals(BigInteger.TWO.pow(64), PerfectSum.countSubsets(new int[64], 0));
    }
}
