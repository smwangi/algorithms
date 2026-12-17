package sorting;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class SortingTest {
    static Stream<int[]> oneSwapInputs() {
        return Stream.of(
                new int[] {1},
                new int[] {1, 2, 3},
                new int[] {2, 2, 1},
                new int[] {2, 1, 1},
                new int[] {4, 2, 3, 1});
    }

    @ParameterizedTest
    @MethodSource("oneSwapInputs")
    void restoresAnArrayWithAtMostOneSwap(int[] values) {
        int[] expected = values.clone();
        Arrays.sort(expected);
        SortAlmostSortedArray.sortByOneSwap(values, values.length);
        assertArrayEquals(expected, values);
    }

    @Test
    void invalidColorCannotLeaveThePartitionStuck() {
        assertThrows(IllegalArgumentException.class, () -> SortArr012.sort012(new int[] {1, 3}, 2));
    }

    @Test
    void breaksLargeFrequencyTiesByDescendingValue() {
        int[] values = new int[256];
        Arrays.fill(values, 128, 256, 1);
        int[] expected = new int[256];
        Arrays.fill(expected, 0, 128, 1);
        assertArrayEquals(expected, SortArrByIncreasingFrequency.frequencySort(values));
    }
}
