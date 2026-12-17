package interviews;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class ArrayQuestionsTest {
    private final ArrayQuestions questions = new ArrayQuestions();

    @Test
    void missingNumberCanBeAtEitherEndOfTheRange() {
        assertEquals(1, questions.missingNumber(new int[] {2, 3}));
        assertEquals(4, questions.missingNumber(new int[] {1, 2, 3}));
        assertEquals(3, questions.getMissingNumber(new int[] {2, 5, 6, 4, 1}));
    }

    @Test
    void stopsComparingWhenEitherHalfRunsOut() {
        int[] values = {9, 4, 3, 3, 1, 8};
        questions.mergeSort(values, 1, 4);
        assertArrayEquals(new int[] {9, 1, 3, 3, 4, 8}, values);
    }

    @Test
    void handlesEmptyAndLargeRotations() {
        int[] values = {1, 2, 3};
        questions.rightRotateArray(values, Integer.MAX_VALUE);
        assertArrayEquals(new int[] {3, 1, 2}, values);
        questions.rotate(new int[0], 3);
        assertArrayEquals(new int[0], questions.productOfArrayExceptSelf(new int[0]));
        assertNull(questions.moveZeros(null));
    }

    @Test
    void distinguishesAtLeastFromStrictlyGreater() {
        int[] values = {2, 3, 1, 2, 4, 3};
        assertEquals(2, questions.minSubArrayLen(7, values));
        assertEquals(3, questions.smallesSubArrayLength(values, 7));
        assertEquals(0, questions.smallesSubArrayLength(values, 15));
    }

    @Test
    void doesNotMistakeWrappedSumsForRealMatches() {
        assertFalse(ArrayQuestions.findSubArray(new int[] {Integer.MAX_VALUE, 1}, Integer.MIN_VALUE));
        assertEquals(-1, questions.arrayMaxConsecutiveSum(new int[] {Integer.MIN_VALUE, -1}));
        int[] numbers = {Integer.MIN_VALUE, -3, -2};
        assertArrayEquals(new int[] {2, 3}, questions.twoSum(numbers, -5));
        assertArrayEquals(new int[] {1, 3}, questions.twoSum2(new int[] {2, 3, 4}, 6));
    }

    @Test
    void checksBothEndsOfARunAndTheFinalCandidate() {
        assertArrayEquals(new int[] {0, 2}, questions.searchRange(new int[] {2, 2, 2}, 2));
        assertArrayEquals(new int[] {0, 0}, questions.searchRange(new int[] {7}, 7));
    }
}
