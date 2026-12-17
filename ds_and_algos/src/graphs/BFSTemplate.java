package graphs;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Breadth-first search (BFS) explores a graph one distance level at a time.
 * Think of an edge as a line you can cross in one footstep. Your distance
 * from the start is the fewest lines you need to cross, not the number of
 * nodes BFS has checked. Standing at the start takes zero footsteps.
 *
 * <p>For example, start at node 0 in this graph:
 * <pre>
 * 1 --- 0 --- 2 --- 3      4 (alone)
 * </pre>
 * The first round checks only 0 (distance 0). The next round checks both
 * 1 and 2 (distance 1): checking 2 second does not make it farther from 0.
 * The following round checks 3 (distance 2). No round reaches 4.
 */
class BFSTemplate {

    /**
     * Finds the shortest distance, not the list of nodes along the path.
     * Each edge counts as one step, so the first round that reaches the
     * target gives its shortest distance.
     *
     * <p>Example calls for the graph above (using {@code java.util.List}):
     * <pre>{@code
     * List<List<Integer>> graph = List.of(
     *     List.of(1, 2),  // neighbors of 0
     *     List.of(0),     // neighbors of 1
     *     List.of(0, 3),  // neighbors of 2
     *     List.of(2),     // neighbors of 3
     *     List.of()       // neighbors of 4
     * );
     * BFSTemplate bfs = new BFSTemplate();
     * bfs.shortestPath(graph, 0, 0); //  0: already at the target
     * bfs.shortestPath(graph, 0, 2); //  1: take one step directly to 2
     * bfs.shortestPath(graph, 0, 3); //  2: go from 0 to 2 to 3
     * bfs.shortestPath(graph, 0, 4); // -1: no path to 4
     * }</pre>
     *
     * @param graph neighbor lists indexed by node number; each neighbor
     *              must also be a valid index in the graph
     * @param start index of the node where the search begins
     * @param target index of the node to find
     * @return the fewest edges from start to target, or -1 if unreachable
     */
    public int shortestPath(
        List<List<Integer>> graph,
        int start,
        int target) {

      Queue<Integer> queue = new LinkedList<>();
      boolean[] visited = new boolean[graph.size()];

      queue.offer(start);
      visited[start] = true;

      int distance = 0;

      while (!queue.isEmpty()) {
        // Freeze this round's count: neighbors added below are one step farther.
        int size = queue.size();

        for (int i = 0; i < size; i++) {
            int node = queue.poll();

            if (node == target) {
                return distance;
            }

            for (int neighbor : graph.get(node)) {
                if (!visited[neighbor]) {
                    queue.offer(neighbor);
                    // Mark it now so another node cannot queue it a second time.
                    visited[neighbor] = true;
                }
            }
        }
        // Every node at this distance has been checked. Advance one level.
        distance++;
      }

      return -1; // target not reachable
    }

    public static void main(String[] args) {
        List<List<Integer>> graph = List.of(
            List.of(1, 2),  // neighbors of 0
            List.of(0),     // neighbors of 1
            List.of(0, 3),  // neighbors of 2
            List.of(2),     // neighbors of 3
            List.of()       // neighbors of 4
        );

        BFSTemplate bfs = new BFSTemplate();
        for (int target : new int[]{0, 2, 3, 4}) {
            int distance = bfs.shortestPath(graph, 0, target);
            System.out.println("Distance from 0 to " + target + ": " + distance);
        }

    }
}