package heaps;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SlowSumTest {
    @Test
    void combinesTheLargestRemainingNumberAtEveryStep() {
        assertEquals(50, SlowSum.getTotalTime(new int[]{1, 2, 3, 4, 5}));
        assertEquals(26, SlowSum.getTotalTime(new int[]{4, 2, 1, 3}));
        assertEquals(0, SlowSum.getTotalTime(new int[]{7}));
    }

    @Test
    void largePenaltiesAreAvailableWithoutSilentOverflow() {
        int[] input = new int[21];
        Arrays.fill(input, 10_000_000);
        // A total of 2 + 3 + ... + 21 copies of the original value.
        assertEquals(2_300_000_000L, SlowSum.getTotalTimeLong(input));
        assertThrows(ArithmeticException.class, () -> SlowSum.getTotalTime(input));
    }
}
