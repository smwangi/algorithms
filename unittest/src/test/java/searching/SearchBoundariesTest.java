package searching;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class SearchBoundariesTest {
    @Test
    void firstIndexMustActuallyMatchTheKey() {
        int[] values = {3, 3, 4};
        assertEquals(-1, FirstAndLastPosition.first(values, 0, 2, 2, 3));
        assertEquals(0, FirstAndLastPosition.first(values, 0, 2, 3, 3));
        assertEquals(0, ArrayRotation.countRotations(new int[] {1, 2, 3}, 3));
    }

    @Test
    void equalEndsCanHideARotationOrAnAbsentKey() {
        assertEquals(1, SearchRotatedArr.search(new int[] {3, 1, 2, 3, 3, 3, 3}, 0, 6, 1));
        int[] equal = new int[100_000];
        assertEquals(-1, SearchRotatedArr.search(equal, 0, equal.length - 1, 1));
    }

    @Test
    void comparesDistancesAndRanksAcrossTheEntireIntRange() {
        int[] extremes = {Integer.MIN_VALUE, Integer.MAX_VALUE};
        assertEquals(Integer.MAX_VALUE, ClosestNumber.findClosest(extremes, 0));
        assertEquals(List.of(Integer.MAX_VALUE), KClosestElements.findKClosestElements(extremes, 1, 10));
        assertEquals(Integer.MAX_VALUE, KthSmallestElem.kthSmallest(extremes, 2, 2));
    }

    @Test
    void totalBoardLengthCanExceedOnePaintersCapacity() {
        int[] boards = {1_000_000_000, 1_000_000_000, 1_000_000_000};
        assertEquals(2_000_000_000, Painter.partition(boards, 3, 2));
        assertThrows(ArithmeticException.class, () -> Painter.partition(boards, 3, 1));
        assertEquals(0, Painter.partition(new int[0], 0, 1));
    }
}
