package matrix;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MatrixAlgorithmsTest {
    @Test
    void includesTheLastHourglassEvenIfEverySumIsNegative() {
        int[][] values = {{-8, -1, -1, -1}, {-8, -8, -1, -8}, {-8, -1, -1, -1}};
        assertEquals(-7, HourGlass.hourglassSum(values));
        assertThrows(IllegalArgumentException.class, () -> HourGlass.hourglassSum(new int[2][3]));
    }

    @Test
    void checksNeighborsAtTheEdgeAndHandlesNegativePeaks() {
        assertEquals(9, PeakElemIn2DArr.findPeak(new int[][] {{9, 2}}, 1, 2));
        assertEquals(-2, PeakElemIn2DArr.findPeak(new int[][] {{-4}, {-2}}, 2, 1));
        assertEquals(7, PeakElemIn2DArr.findPeak(new int[][] {{1, 2, 3, 4, 5, 6, 7}}, 1, 7));
    }

    @Test
    void clockwiseRotationPreservesTheOriginalSquareStorage() {
        int[][] image = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        assertSame(image, new RotateArrayMatrix().rotateImage(image));
        assertArrayEquals(new int[][] {{7, 4, 1}, {8, 5, 2}, {9, 6, 3}}, image);
    }

    @Test
    void rotatingACopyExchangesHeightAndWidth() {
        int[][] image = {{1, 2, 3}, {4, 5, 6}};
        assertArrayEquals(new int[][] {{4, 1}, {5, 2}, {6, 3}}, RotateImage.rotateImage(image));
    }

    @Test
    void searchesTheLastCandidateWithoutAssumingAdjacentColumnsExist() {
        int[][] matrix = {{1, 2}, {4, 5}};
        assertArrayEquals(new int[] {1, 1}, SearchSortedMatrix.findPosition(matrix, 2, 2, 5));
        assertArrayEquals(new int[0], SearchSortedMatrix.findPosition(matrix, 2, 2, 3));
        assertArrayEquals(new int[] {1, 0}, SearchSortedMatrix.findPosition(new int[][] {{1}, {3}}, 2, 1, 3));
        assertArrayEquals(new int[] {0, 0}, SearchSortedMatrix.findPosition(new int[][] {{7}}, 1, 1, 7));
    }
}
