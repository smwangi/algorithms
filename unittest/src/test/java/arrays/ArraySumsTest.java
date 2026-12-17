package arrays;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArraySumsTest {

    @Test
    void countsInclusiveRangesIncludingRepeatedPrefixes() {
        assertEquals(3, CountRangeSum.countRangeSum(new int[]{-2, 5, -1}, -2, 2));
        assertEquals(6, CountRangeSum.countRangeSum(new int[]{0, 0, 0}, 0, 0));
        assertEquals(0, CountRangeSum.countRangeSum(new int[]{Integer.MAX_VALUE, 1},
                Integer.MIN_VALUE, Integer.MIN_VALUE));
        assertEquals(0, CountRangeSum.countRangeSum(new int[0], 0, 0));
        assertThrows(ArithmeticException.class, () -> CountRangeSum.countRangeSum(new int[65_536], 0, 0));
    }

    @Test
    void halfSumCanBeAnInteriorValueOrAbsentBetweenTwoElements() {
        int[] match = {-2, 1, 3};
        int[] large = {1, Integer.MAX_VALUE - 1, Integer.MAX_VALUE};
        for (int[] numbers : new int[][]{match, large}) {
            assertTrue(HalfArraySum.checkForElement(numbers, numbers.length));
            assertTrue(HalfArraySum.checkForElement2(numbers, numbers.length));
        }
        assertFalse(HalfArraySum.checkForElement(new int[]{2, 4}, 2));
        assertFalse(HalfArraySum.checkForElement(new int[]{-2, -1}, 2));
    }

    @Test
    void startValueDependsOnOriginalPrefixOrder() {
        int[] values = {5, -5, -2};
        assertEquals(3, MinStartValue.minStartValueA(values));
        assertArrayEquals(new int[]{5, -5, -2}, values);
        int[] large = {Integer.MAX_VALUE, 1};
        assertEquals(1, MinStartValue.minStartValue(large));
        assertEquals(1, MinStartValue.minStartVal(large));
    }

    @Test
    void positiveWindowCanCrossTheIntLimitBeforeShrinking() {
        int[] values = {Integer.MAX_VALUE - 1, 2};
        assertEquals(2, MinSizesubArraySum.minSubArrayLen(Integer.MAX_VALUE, values));
        assertEquals(2, SmallestSubArrLen.findSmallestSubarrayLen(values, Integer.MAX_VALUE));
    }

    @Test
    void missingNumberIncludesBothEndpoints() {
        assertEquals(1, MissingNumber.missingNum(new int[]{3, 2}));
        assertEquals(3, MissingNumber.missingNum(new int[]{2, 1}));
        assertEquals(1, MissingNumber.getMissingNumber(new int[0]));
        assertEquals(50001, MissingNumber.getMissingNumber2(IntStream.rangeClosed(1, 50000).toArray()));
    }

    @Test
    void pairAndTripletComparisonsDoNotWrapAround() {
        assertEquals(0, CountPairsGivenSum.getPairsCount2(new int[]{Integer.MAX_VALUE, 1}, Integer.MIN_VALUE));
        assertEquals(1_249_975_000, CountPairsGivenSum.getPairsCount2(new int[50000], 0));
        assertEquals(1, DivisibleSumPairs.divisibleSumPairs(2, 3, new int[]{Integer.MAX_VALUE, 2}));
        assertFalse(ThreeSum.find3Numbers(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, 2}, 0));
        assertArrayEquals(new int[]{1, 2},
                TwoSumSorted.twoSum(new int[]{-3, 1, Integer.MAX_VALUE, Integer.MAX_VALUE}, -2));
    }

    @Test
    void integerEndpointsAreNotOneApart() {
        int[] values = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        assertEquals(0, KDiffPairs.findPairs(values, 1));
        assertEquals(0, KDiffPairs.findPairs2(values, 1));
    }

    @Test
    void interiorNegativeProductCannotWrapIntoALargePositiveProduct() {
        int[] values = {0, 3, 10, 10, 10, 10, -10, 10, 10, 10, 10, 0};
        assertEquals(30000, MaxProductSubArray.maxProduct(values));
        assertEquals(30000, MaxProductSubArray.maxProduct2(values));
        assertEquals(30000, MaxProductSubArray.maxProduct3(values));
    }

    @Test
    void nestedPrimitiveArraysUseTheirOwnDepth() {
        assertEquals(12, ProductSum.productSum(Arrays.asList(5, 2, new int[]{7, -1}, 3,
                Arrays.asList(6, new int[]{-13, 8}, 4))));
    }
}
