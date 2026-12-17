package graphs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class GraphValidPath {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        // Edge Cases
        if (source == destination) {
            return true;
        }
        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int[] edge : edges) {
            if (!map.containsKey(edge[0])) {
                map.put(edge[0], new ArrayList<>());
            }

            if (!map.containsKey(edge[1])) {
                map.put(edge[1], new ArrayList<>());
            }
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
        }

        // A long chain can exhaust the call stack. Queue each vertex at most once.
        Queue<Integer> q = new ArrayDeque<>();
        boolean[] visited = new boolean[n];
        visited[source] = true;
        q.add(source);

        while (!q.isEmpty()) {
            for (int neighbor : map.getOrDefault(q.remove(), List.of())) {
                if (neighbor == destination) {
                    return true;
                }
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
        return false;
    }
}
