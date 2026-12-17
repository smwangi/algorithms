package graphs;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Given a network of n nodes, labeled from 1 to n, also given times, a list of travel times as directed edges times[i] = (Ui,Vi,Wi),
 * where Ui is the source node, Vi is the target node, and Wi is the time it takes for a signal to travel from source to target.
 * We will send a signal from a given node k, return the minimum time it takes for all the nodes n to receive the signal else return -1
 * if impossible for all nodes to receive the signal.
 */
public class NetworkDelayTime {
    private record Arrival(int node, long time) {}

    public int networkDelayTime(int[][] times, int n, int k) {
        // Create an adjacency list
        Map<Integer, List<int[]>> adjacency = new HashMap<>();
        //Store source as key, and destination and time as values
        for (int[] time : times) {
            int source = time[0];
            int destination = time[1];
            int travelTime = time[2];
            adjacency.computeIfAbsent(
                    source,
                    key -> new ArrayList<>()).add(new int[] {destination, travelTime});
        }
        PriorityQueue<Arrival> pq = new PriorityQueue<>(Comparator.comparingLong(Arrival::time));
        pq.offer(new Arrival(k, 0));
        Set<Integer> visited = new HashSet<>();

        while (!pq.isEmpty()) {
            Arrival current = pq.poll();
            // The first arrival popped for a node is its earliest, not necessarily
            // the first one queued: a two-hop route can beat a slow direct edge.
            if (!visited.add(current.node())) {
                continue;
            }
            if (visited.size() == n) {
                return Math.toIntExact(current.time());
            }
            for (int[] edge : adjacency.getOrDefault(current.node(), List.of())) {
                if (!visited.contains(edge[0])) {
                    pq.offer(new Arrival(edge[0], current.time() + edge[1]));
                }
            }
        }
        return -1;
    }
}
