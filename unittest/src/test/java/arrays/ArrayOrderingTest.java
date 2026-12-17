package arrays;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ArrayOrderingTest {
    @Test
    void equalValuesShareARankAndOnlySingletonsCanBeFirstUnique() {
        int[] values = {8, -1, 2, 2, 3, 8};
        assertArrayEquals(new int[] {4, 0, 1, 1, 3, 4}, SmallerNumbersThanCurrent.smallerNumbersThanCurrent(values));
        assertEquals(OptionalInt.of(-1), FirstNonRepeatingNum.firstNonRepeating(values));
        assertEquals(OptionalInt.empty(), FirstNonRepeatingNum.firstNonRepeating(new int[] {2, 2}));
    }

    @Test
    void slidingWindowsExcludeExpiredValuesAndIncludeBothEdges() {
        int[] input = {9, 8, 7, 1, 2, 3, 0};
        int[] expected = {9, 8, 7, 3, 3};
        assertArrayEquals(expected, SlidingWindowMax.maxSlidingWindow(input, 3));
        assertArrayEquals(expected, SlidingWindowMax.slidingWindowMaxDP(input, 3));
        assertArrayEquals(input, SlidingWindowMax.maxSlidingWindow(input, 1));
        assertArrayEquals(new int[0], SlidingWindowMax.slidingWindowMax(input, 9));
        assertArrayEquals(new int[0], SlidingWindowMax.slidingWindowMaxDP(input, 9));
        assertArrayEquals(new int[0], SlidingWindowMax.maxSlidingWindow(input, 9));
    }

    @Test
    void mergesTouchingAndNestedIntervalsInStartOrder() {
        int[][] input = {{9, 10}, {2, 4}, {6, 8}, {1, 5}, {5, 6}};
        assertArrayEquals(new int[][]{{1, 8}, {9, 10}}, MergeOverlappingIntervals.merge(input));
        assertArrayEquals(new int[0][], MergeOverlappingIntervals.merge(new int[0][]));
    }

    @Test
    void mergeLeavesUnusedCapacityAlone() {
        int[] first = {1, 4, 0, 0, 99};
        new MergeArray().merge2(first, 2, new int[]{2, 3}, 2);
        assertArrayEquals(new int[]{1, 2, 3, 4, 99}, first);
    }

    @Test
    void equalSuffixDoesNotCreateAPermutationPivot() {
        int[] values = {1, 2, 2};
        NextPermutation.nextPermutation2(values);
        assertArrayEquals(new int[]{2, 1, 2}, values);
        int[] last = {3, 2, 2};
        NextPermutation.nextPermutation2(last);
        assertArrayEquals(new int[]{2, 2, 3}, last);
        NextPermutation.reverse1(last);
        assertArrayEquals(new int[]{3, 2, 2}, last);
    }

    @Test
    void largestNumberConcatenatesDigitsWithoutListPunctuation() {
        int[] values = {3, 30, 34, 5, 9};
        assertEquals("9534330", LargestNumber.largestNumber(values));
        assertEquals("0", LargestNumber.largestNumber(new int[]{0, 0}));
        assertEquals("0", new LargestNumber().largestNumber2(new int[]{0, 0}));
    }

    @Test
    void distanceCountsOccurrencesAndRejectsAnyCloseNeighbour() {
        int[] values = {5, 5, -4, Integer.MIN_VALUE};
        int[] other = {5, 0};
        DistanceBtnArrays distance = new DistanceBtnArrays();
        ShortestDistanceBtnNumbersInArray alternate = new ShortestDistanceBtnNumbersInArray();
        assertEquals(2, distance.findTheDistanceValue(values, other, 2));
        assertEquals(2, alternate.findTheDistanceValue(values, other, 2));
        assertEquals(4, distance.findTheDistanceValue(values, new int[0], 2));
        assertEquals(4, alternate.findTheDistanceValue(values, new int[0], 2));
        assertEquals(2, ShortestDistanceBtnNumbers.shortestDistance(new int[]{2, 1, 2}, 2, 2));
    }

    @Test
    void bestDifferenceUsesDistinctIndicesOnDecreasingInput() {
        assertEquals(-1, MaxArrElemDiff.diff2(new int[]{6, 3, 2}));
        int[] values = {Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};
        assertEquals(0, MaxArrElemDiff.diff(values));
        assertEquals(0, MaxArrElemDiff.diff2(values));
    }

    @Test
    void missingOccurrencesIncludeTheUnmatchedTailOnlyOnce() {
        assertArrayEquals(new int[]{-2, 0, 4, 7},
                MissingNumbers.missingNumbers(new int[]{-2, 1}, new int[]{-2, 1, -2, 0, 4, 7, 7}));
    }

    @Test
    void deduplicatesSeparatedValuesWhilePreservingFirstOccurrences() {
        int[] values = {3, 1, 3, 2, 1};
        int count = RemoveArrayDuplicates.removeDuplicatesUnSortedArr(values);
        assertArrayEquals(new int[]{3, 1, 2}, Arrays.copyOf(values, count));
    }

    @Test
    void sortedUnionIncludesEachValueOnlyOnce() {
        assertArrayEquals(new int[]{1, 2, 3, 4}, UnionAndIntersectionArrays.intersectionUnion(
                new int[]{1, 1, 3}, new int[]{2, 3, 4, 4}, 3, 4));
    }

    @Test
    void negativeOddsBelongOnTheRight() {
        int[] values = {3, 2, -1};
        assertArrayEquals(new int[]{2, 3, -1}, SeparateOddsAndEvens.arrange(values));
        OddEven.alternateRearrange(new int[0], 0);
    }

    @Test
    void squaresAreReturnedWithoutOverwritingTheInput() {
        int[] values = {-3, 1, 2};
        assertArrayEquals(new int[]{1, 4, 9}, SortedSquaredArr.sortedSquaredArray(values));
        assertArrayEquals(new int[]{-3, 1, 2}, values);
    }

    @Test
    void tiesPreferTheSmallestBirdId() {
        assertEquals(1, MigratoryBirds.migratoryBirds(Arrays.asList(5, 1, 3, 5, 1)));
    }
}
