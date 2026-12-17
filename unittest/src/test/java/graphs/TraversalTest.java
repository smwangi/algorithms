package graphs;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TraversalTest {
    @Test
    void mapBasedTraversalsSupportSparseLabels() {
        AdjacencyListExample.Graph graph = new AdjacencyListExample.Graph();
        graph.addEdge(10, 20);
        assertEquals("BFS Traversal: 10 20", outputOf(() -> graph.bfs(10)));
        assertEquals("DFS Traversal: 10 20", outputOf(() -> graph.dfs(10)));
    }

    @Test
    void repeatedDfsStartsWithFreshMarks() {
        DFSImplementation.GraphDfs graph = new DFSImplementation().new GraphDfs(2);
        graph.addEdge(0, 1);
        graph.addEdge(1, 0);
        assertEquals("0 1", outputOf(() -> graph.DFS(0)));
        assertEquals("1 0", outputOf(() -> graph.DFS(1)));
    }

    private String outputOf(Runnable traversal) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream stream = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            System.setOut(stream);
            traversal.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8).trim().replaceAll("\\s+", " ");
    }
}
