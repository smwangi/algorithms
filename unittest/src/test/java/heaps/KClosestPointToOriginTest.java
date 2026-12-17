package heaps;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class KClosestPointToOriginTest {
    private final KClosestPointToOrigin solver = new KClosestPointToOrigin();

    @Test
    void largeCoordinatesDoNotWrapIntoSmallDistances() {
        int[][] points = {{50_000, 0}, {Integer.MIN_VALUE, Integer.MIN_VALUE}, {1, 1}};
        assertArrayEquals(new int[]{1, 1}, solver.kClosest(points, 1)[0]);
        assertThrows(ArithmeticException.class, () -> solver.dist(points[0]));
    }

    @Test
    void takesExactlyKPointsAtATiedCutoff() {
        int[][] points = {{1, 0}, {0, 1}, {0, 0}};
        int[][] closest = solver.kClosest(points, 2);
        assertEquals(2, closest.length);
        assertEquals(1, solver.dist(closest[0]) + solver.dist(closest[1]));
    }

    @Test
    void printedCoordinatesIncludeTheLastPointAndRepeatedRows() {
        PrintStream original = System.out;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(output);
            KClosestPointToOrigin.printClosestPoints(new int[][]{{9, 9}, {1, 2}, {1, 2}}, 2);
        } finally {
            System.setOut(original);
        }
        assertEquals("[[1, 2], [1, 2]]", bytes.toString(StandardCharsets.UTF_8).strip());
    }
}
