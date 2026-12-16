package leetcode.math_bits.lc_3547_maximum_sum_of_edge_values_in_a_graph.java;

// Problem: Maximum Sum of Edge Values in a Graph
// Approach 3/3: Greedy value assignment on paths to maximize edge sum in an undirected graph by coderkb
// Source: https://leetcode.com/problems/maximum-sum-of-edge-values-in-a-graph/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3547 - Maximum Sum of Edge Values in a Graph (Hard)
 *
 * You are given an undirected connected graph of n nodes, numbered from 0 to n - 1. Each node is connected
 * to at most 2 other nodes.
 *
 * The graph consists of m edges, represented by a 2D array edges, where edges[i] = [a_i, b_i] indicates
 * that there is an edge between nodes a_i and b_i.
 *
 * You have to assign a unique value from 1 to n to each node. The value of an edge will be the product of
 * the values assigned to the two nodes it connects.
 *
 * Your score is the sum of the values of all edges in the graph.
 *
 * Return the maximum score you can achieve.
 *
 * Example 1:
 *
 * Input: n = 4, edges = [[0,1],[1,2],[2,3]]
 *
 * Output: 23
 *
 * Explanation:
 *
 * The diagram above illustrates an optimal assignment of values to nodes. The sum of the values of the
 * edges is: (1 * 3) + (3 * 4) + (4 * 2) = 23.
 *
 * Example 2:
 *
 * Input: n = 6, edges = [[0,3],[4,5],[2,0],[1,3],[2,4],[1,5]]
 *
 * Output: 82
 *
 * Explanation:
 *
 * The diagram above illustrates an optimal assignment of values to nodes. The sum of the values of the
 * edges is: (1 * 2) + (2 * 4) + (4 * 6) + (6 * 5) + (5 * 3) + (3 * 1) = 82.
 *
 * Constraints:
 *
 * - 1 <= n <= 5 * 10^4
 *
 * - m == edges.length
 *
 * - 1 <= m <= n
 *
 * - edges[i].length == 2
 *
 * - 0 <= a_i, b_i < n
 *
 * - a_i != b_i
 *
 * - There are no repeated edges.
 *
 * - The graph is connected.
 *
 * - Each node is connected to at most 2 other nodes.
 */
public class Solution3547_MaximumSumOfEdgeValuesInAGraph_Approach3 {
    // Helper to find connected path from a node using BFS
    private void findPath(List<List<Integer>> graph, int src, boolean[] visited, List<Integer> path) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(src);
        visited[src] = true;

        while (!queue.isEmpty()) {
            int top = queue.poll();
            path.add(top);
            for (int next : graph.get(top)) {
                if (!visited[next]) {
                    visited[next] = true;
                    queue.add(next);
                }
            }
        }
    }

    public long maxScore(int n, int[][] edges) {
        // Build graph and degree map
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; ++i) graph.add(new ArrayList<>());
        int[] degree = new int[n];
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
            degree[edge[0]]++;
            degree[edge[1]]++;
        }

        int[] values = new int[n];
        Arrays.fill(values, -1);
        boolean[] visited = new boolean[n];
        int valueToAssign = 1;

        // Step 1: Handle isolated nodes
        for (int i = 0; i < n; ++i) {
            if (degree[i] == 0) values[i] = valueToAssign++;
        }

        // Step 2: Handle path-like components (trees)
        List<List<Integer>> normalPaths = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (degree[i] == 1 && !visited[i]) {
                path.clear();
                findPath(graph, i, visited, path);
                normalPaths.add(new ArrayList<>(path));
            }
        }

        // Sort by size to assign bigger values to longer paths
        normalPaths.sort(Comparator.comparingInt(List::size));
        for (List<Integer> normalPath : normalPaths) {
            int size = normalPath.size();
            int low = 0, high = size - 1;
            while (low <= high) {
                values[normalPath.get(low)] = valueToAssign++;
                if (low != high) values[normalPath.get(high)] = valueToAssign++;
                ++low;
                --high;
            }
        }

        // Step 3: Handle cyclic paths
        List<List<Integer>> cyclicPaths = new ArrayList<>();
        for (int i = 0; i < n; ++i) {
            if (degree[i] == 2 && !visited[i]) {
                path.clear();
                findPath(graph, i, visited, path);
                cyclicPaths.add(new ArrayList<>(path));
            }
        }

        for (List<Integer> cyclePath : cyclicPaths) {
            for (int node : cyclePath) {
                values[node] = valueToAssign++;
            }
        }

        // Step 4: Compute final score
        long ans = 0;
        for (int[] edge : edges) {
            ans += (long) values[edge[0]] * values[edge[1]];
        }

        return ans;
    }
}
