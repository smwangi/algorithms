package graphs;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class WeightedPathsTest {
    @Test
    void delayIsTheLastNodesEarliestArrival() {
        int[][] times = {{1, 2, 10}, {1, 3, 1}, {3, 2, 2}, {2, 4, 0}, {4, 1, 1}};
        NetworkDelayTime network = new NetworkDelayTime();
        assertEquals(3, network.networkDelayTime(times, 4, 1));
        assertEquals(-1, network.networkDelayTime(times, 5, 1));
        assertEquals(0, network.networkDelayTime(new int[0][], 1, 1));
    }

    @Test
    void overflowingDetourDoesNotBeatADirectPath() {
        ArrayList<ArrayList<DijkstraAlgorithm.AdjListNode>> graph = new ArrayList<>();
        graph.add(new ArrayList<>(List.of(
                new DijkstraAlgorithm.AdjListNode(1, 1), new DijkstraAlgorithm.AdjListNode(2, 5))));
        graph.add(new ArrayList<>(List.of(new DijkstraAlgorithm.AdjListNode(2, Integer.MAX_VALUE))));
        graph.add(new ArrayList<>());
        assertArrayEquals(new int[]{0, 1, 5}, DijkstraAlgorithm.dijkstra(3, graph, 0));
    }
}
