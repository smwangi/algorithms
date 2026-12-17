package graphs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class BreadthFirstSearchTest {
    @ParameterizedTest
    @CsvSource({"0, 0", "2, 1", "3, 2", "4, -1"})
    void distanceCountsEdgesNotNodesVisited(int target, int expected) {
        List<List<Integer>> graph = List.of(List.of(1, 2), List.of(0), List.of(0, 3), List.of(2), List.of());
        assertEquals(expected, new BFSTemplate().shortestPath(graph, 0, target));
    }

    @Test
    void simultaneousSourcesReachTheMiddleOnlyOnce() {
        RottingOranges solver = new RottingOranges();
        assertEquals(2, solver.orangesRotting(new int[][] {{2, 1, 1, 1, 2}}));
        assertEquals(-1, solver.orangesRotting(new int[][] {{2, 0, 1}}));
        assertEquals(0, solver.orangesRotting(new int[][] {{0, 2}}));
    }
}
