package graphs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.function.IntPredicate;

public class AdjacencyListExample {
    public static void main(String[] args) {

        Graph graph = new Graph();
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);

        graph.bfs(0);
        graph.dfs(0);
    }
    //BFS
    static class Graph {
        Map<Integer, List<Integer>> adjList = new HashMap<>();

        // Adding elements to adjacency list (undirected)
        void addEdge(int source, int destination)   {
            adjList.computeIfAbsent(source, k -> new ArrayList<>()).add(destination);
            adjList.computeIfAbsent(destination, k -> new ArrayList<>()).add(source);
        }

        void bfs(int startNode) {
            // Labels like 10 and 20 are valid map keys, not indices in a two-element array.
            Set<Integer> visited = new HashSet<>();
            Queue<Integer> queue = new LinkedList<>();
            visited.add(startNode);
            queue.add(startNode);

            System.out.println("BFS Traversal:");
            while (!queue.isEmpty())    {
                int currentNode = queue.poll();
                System.out.print(currentNode + " ");
                for (int neighbour : adjList.getOrDefault(currentNode, Collections.emptyList()))    {
                    if (visited.add(neighbour)) {
                        queue.add(neighbour);
                    }
                }
            }
            System.out.println();
        }

        void dfsRecursive(int v, boolean[] visited)  {
            dfsRecursive(v, node -> {
                boolean firstVisit = !visited[node];
                visited[node] = true;
                return firstVisit;
            });
        }

        private void dfsRecursive(int v, IntPredicate markIfNew) {
            if (!markIfNew.test(v)) {
                return;
            }
            System.out.print(v + " ");

            for (int neighbour : adjList.getOrDefault(v, Collections.emptyList()))    {
                dfsRecursive(neighbour, markIfNew);
            }
        }

        void dfs(int startNode) {
            Set<Integer> visited = new HashSet<>();
            System.out.println("DFS Traversal:");
            dfsRecursive(startNode, visited::add);
            System.out.println();
        }
    }
}
