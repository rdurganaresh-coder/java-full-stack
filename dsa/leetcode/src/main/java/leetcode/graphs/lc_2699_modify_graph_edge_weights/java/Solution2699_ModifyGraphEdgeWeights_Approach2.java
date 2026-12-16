package leetcode.graphs.lc_2699_modify_graph_edge_weights.java;

// Problem: Modify Graph Edge Weights
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/modify-graph-edge-weights/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2699 - Modify Graph Edge Weights (Hard)
 *
 * You are given an undirected weighted connected graph containing n nodes labeled from 0 to n - 1, and an
 * integer array edges where edges[i] = [a_i, b_i, w_i] indicates that there is an edge between nodes a_i
 * and b_i with weight w_i.
 *
 * Some edges have a weight of -1 (w_i = -1), while others have a positive weight (w_i > 0).
 *
 * Your task is to modify all edges with a weight of -1 by assigning them positive integer values in the
 * range [1, 2 * 10^9] so that the shortest distance between the nodes source and destination becomes equal
 * to an integer target. If there are multiple modifications that make the shortest distance between source
 * and destination equal to target, any of them will be considered correct.
 *
 * Return an array containing all edges (even unmodified ones) in any order if it is possible to make the
 * shortest distance from source to destination equal to target, or an empty array if it's impossible.
 *
 * Note: You are not allowed to modify the weights of edges with initial positive weights.
 *
 * Example 1:
 *
 * Input: n = 5, edges = [[4,1,-1],[2,0,-1],[0,3,-1],[4,3,-1]], source = 0, destination = 1, target = 5
 * Output: [[4,1,1],[2,0,1],[0,3,3],[4,3,1]]
 * Explanation: The graph above shows a possible modification to the edges, making the distance from 0 to 1
 * equal to 5.
 *
 * Example 2:
 *
 * Input: n = 3, edges = [[0,1,-1],[0,2,5]], source = 0, destination = 2, target = 6
 * Output: []
 * Explanation: The graph above contains the initial edges. It is not possible to make the distance from 0
 * to 2 equal to 6 by modifying the edge with weight -1. So, an empty array is returned.
 *
 * Example 3:
 *
 * Input: n = 4, edges = [[1,0,4],[1,2,3],[2,3,5],[0,3,-1]], source = 0, destination = 2, target = 6
 * Output: [[1,0,4],[1,2,3],[2,3,5],[0,3,1]]
 * Explanation: The graph above shows a modified graph having the shortest distance from 0 to 2 as 6.
 *
 * Constraints:
 *
 * - 1 <= n <= 100
 *
 * - 1 <= edges.length <= n * (n - 1) / 2
 *
 * - edges[i].length == 3
 *
 * - 0 <= a_i, b_i < n
 *
 * - w_i = -1 or 1 <= w_i <= 10^7
 *
 * - a_i != b_i
 *
 * - 0 <= source, destination < n
 *
 * - source != destination
 *
 * - 1 <= target <= 10^9
 *
 * - The graph is connected, and there are no self-loops or repeated edges
 */
public class Solution2699_ModifyGraphEdgeWeights_Approach2 {

    List<int[]>[] graph;
    private static final int INF = (int) 2e9;

    public int[][] modifiedGraphEdges(
        int n,
        int[][] edges,
        int source,
        int destination,
        int target
    ) {
        // Step 1: Build the graph, excluding edges with -1 weights
        graph = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            if (edge[2] != -1) {
                graph[edge[0]].add(new int[] { edge[1], edge[2] });
                graph[edge[1]].add(new int[] { edge[0], edge[2] });
            }
        }

        // Step 2: Compute the initial shortest distance from source to destination
        int currentShortestDistance = runDijkstra(n, source, destination);
        if (currentShortestDistance < target) {
            return new int[0][0];
        }

        boolean matchesTarget = (currentShortestDistance == target);

        // Step 3: Iterate through each edge to adjust its weight if necessary
        for (int[] edge : edges) {
            if (edge[2] != -1) continue; // Skip edges with already known weights

            // Set edge weight to a large value if current distance matches target, else set
            // to 1
            edge[2] = matchesTarget ? INF : 1;
            graph[edge[0]].add(new int[] { edge[1], edge[2] });
            graph[edge[1]].add(new int[] { edge[0], edge[2] });

            // Step 4: If current shortest distance does not match target
            if (!matchesTarget) {
                // Compute the new shortest distance with the updated edge weight
                int newDistance = runDijkstra(n, source, destination);
                // If the new distance is within the target range, update edge weight to match
                // target
                if (newDistance <= target) {
                    matchesTarget = true;
                    edge[2] += target - newDistance;
                }
            }
        }

        // Return modified edges if the target distance is achieved, otherwise return an
        // empty result
        return matchesTarget ? edges : new int[0][0];
    }

    // Dijkstra's algorithm to find the shortest path distance
    private int runDijkstra(int n, int source, int destination) {
        int[] minDistance = new int[n];
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> a[1] - b[1]
        );

        Arrays.fill(minDistance, INF);
        minDistance[source] = 0;
        minHeap.add(new int[] { source, 0 });

        while (!minHeap.isEmpty()) {
            int[] curr = minHeap.poll();
            int u = curr[0];
            int d = curr[1];

            if (d > minDistance[u]) continue;

            for (int[] neighbor : graph[u]) {
                int v = neighbor[0];
                int weight = neighbor[1];

                if (d + weight < minDistance[v]) {
                    minDistance[v] = d + weight;
                    minHeap.add(new int[] { v, minDistance[v] });
                }
            }
        }

        return minDistance[destination];
    }
}
