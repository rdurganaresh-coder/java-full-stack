package leetcode.backtracking.lc_2065_maximum_path_quality_of_a_graph.java;

// Problem: Maximum Path Quality of a Graph
// Approach 3/3: Maximum Path Quality of a Graph
// Source: https://leetcode.com/problems/maximum-path-quality-of-a-graph/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2065 - Maximum Path Quality of a Graph (Hard)
 *
 * There is an undirected graph with n nodes numbered from 0 to n - 1 (inclusive). You are given a 0-indexed
 * integer array values where values[i] is the value of the i^th node. You are also given a 0-indexed 2D
 * integer array edges, where each edges[j] = [u_j, v_j, time_j] indicates that there is an undirected edge
 * between the nodes u_j and v_j,_ and it takes time_j seconds to travel between the two nodes. Finally, you
 * are given an integer maxTime.
 *
 * A valid path in the graph is any path that starts at node 0, ends at node 0, and takes at most maxTime
 * seconds to complete. You may visit the same node multiple times. The quality of a valid path is the sum
 * of the values of the unique nodes visited in the path (each node's value is added at most once to the
 * sum).
 *
 * Return the maximum quality of a valid path.
 *
 * Note: There are at most four edges connected to each node.
 *
 * Example 1:
 *
 * Input: values = [0,32,10,43], edges = [[0,1,10],[1,2,15],[0,3,10]], maxTime = 49
 * Output: 75
 * Explanation:
 * One possible path is 0 -> 1 -> 0 -> 3 -> 0. The total time taken is 10 + 10 + 10 + 10 = 40 <= 49.
 * The nodes visited are 0, 1, and 3, giving a maximal path quality of 0 + 32 + 43 = 75.
 *
 * Example 2:
 *
 * Input: values = [5,10,15,20], edges = [[0,1,10],[1,2,10],[0,3,10]], maxTime = 30
 * Output: 25
 * Explanation:
 * One possible path is 0 -> 3 -> 0. The total time taken is 10 + 10 = 20 <= 30.
 * The nodes visited are 0 and 3, giving a maximal path quality of 5 + 20 = 25.
 *
 * Example 3:
 *
 * Input: values = [1,2,3,4], edges = [[0,1,10],[1,2,11],[2,3,12],[1,3,13]], maxTime = 50
 * Output: 7
 * Explanation:
 * One possible path is 0 -> 1 -> 3 -> 1 -> 0. The total time taken is 10 + 13 + 13 + 10 = 46 <= 50.
 * The nodes visited are 0, 1, and 3, giving a maximal path quality of 1 + 2 + 4 = 7.
 *
 * Constraints:
 *
 * - n == values.length
 *
 * - 1 <= n <= 1000
 *
 * - 0 <= values[i] <= 10^8
 *
 * - 0 <= edges.length <= 2000
 *
 * - edges[j].length == 3
 *
 * - 0 <= u_j < v_j <= n - 1
 *
 * - 10 <= time_j, maxTime <= 100
 *
 * - All the pairs [u_j, v_j] are unique.
 *
 * - There are at most four edges connected to each node.
 *
 * - The graph may not be connected.
 */
public class Solution2065_MaximumPathQualityOfAGraph_Approach3 {
    int maxQuality = 0;

    public int maximalPathQuality(int[] values, int[][] edges, int maxTime) {
        int n = values.length;

        // Build graph
        List<int[]>[] graph = new ArrayList[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();

        for (int[] e : edges) {
            graph[e[0]].add(new int[]{e[1], e[2]});
            graph[e[1]].add(new int[]{e[0], e[2]});
        }

        int[] visited = new int[n];

        dfs(0, 0, 0, values, graph, visited, maxTime);

        return maxQuality;
    }

    private void dfs(int node, int time, int score, int[] values,
                     List<int[]>[] graph, int[] visited, int maxTime) {

        if (time > maxTime) return;

        // If first time visiting node → add value
        if (visited[node] == 0) {
            score += values[node];
        }

        visited[node]++;

        // If back at node 0 → update answer
        if (node == 0) {
            maxQuality = Math.max(maxQuality, score);
        }

        // Explore neighbors
        for (int[] nei : graph[node]) {
            int next = nei[0];
            int t = nei[1];

            dfs(next, time + t, score, values, graph, visited, maxTime);
        }

        // Backtrack
        visited[node]--;
    }
}
