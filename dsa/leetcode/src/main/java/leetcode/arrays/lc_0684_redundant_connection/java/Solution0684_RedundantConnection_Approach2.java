package leetcode.arrays.lc_0684_redundant_connection.java;

// Problem: Redundant Connection
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/redundant-connection/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #684 - Redundant Connection (Medium)
 *
 * In this problem, a tree is an undirected graph that is connected and has no cycles.
 *
 * You are given a graph that started as a tree with n nodes labeled from 1 to n, with one additional edge
 * added. The added edge has two different vertices chosen from 1 to n, and was not an edge that already
 * existed. The graph is represented as an array edges of length n where edges[i] = [a_i, b_i] indicates
 * that there is an edge between nodes a_i and b_i in the graph.
 *
 * Return an edge that can be removed so that the resulting graph is a tree of n nodes. If there are
 * multiple answers, return the answer that occurs last in the input.
 *
 * Example 1:
 *
 * Input: edges = [[1,2],[1,3],[2,3]]
 * Output: [2,3]
 *
 * Example 2:
 *
 * Input: edges = [[1,2],[2,3],[3,4],[1,4],[1,5]]
 * Output: [1,4]
 *
 * Constraints:
 *
 * - n == edges.length
 *
 * - 3 <= n <= 1000
 *
 * - edges[i].length == 2
 *
 * - 1 <= a_i < b_i <= edges.length
 *
 * - a_i != b_i
 *
 * - There are no repeated edges.
 *
 * - The given graph is connected.
 */
public class Solution0684_RedundantConnection_Approach2 {

    int cycleStart = -1;

    // Perform the DFS and store a node in the cycle as cycleStart.
    private void DFS(
        int src,
        boolean[] visited,
        List<Integer>[] adjList,
        int[] parent
    ) {
        visited[src] = true;

        for (int adj : adjList[src]) {
            if (!visited[adj]) {
                parent[adj] = src;
                DFS(adj, visited, adjList, parent);
                // If the node is visited and the parent is different then the
                // node is part of the cycle.
            } else if (adj != parent[src] && cycleStart == -1) {
                cycleStart = adj;
                parent[adj] = src;
            }
        }
    }

    public int[] findRedundantConnection(int[][] edges) {
        int N = edges.length;

        boolean[] visited = new boolean[N];
        int[] parent = new int[N];
        Arrays.fill(parent, -1);

        List<Integer>[] adjList = new ArrayList[N];
        for (int i = 0; i < N; i++) {
            adjList[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            adjList[edge[0] - 1].add(edge[1] - 1);
            adjList[edge[1] - 1].add(edge[0] - 1);
        }

        DFS(0, visited, adjList, parent);

        Map<Integer, Integer> cycleNodes = new HashMap<>();
        int node = cycleStart;
        // Start from the cycleStart node and backtrack to get all the nodes in
        // the cycle. Mark them all in the map.
        do {
            cycleNodes.put(node, 1);
            node = parent[node];
        } while (node != cycleStart);

        // If both nodes of the edge were marked as cycle nodes then this edge
        // can be removed.
        for (int i = edges.length - 1; i >= 0; i--) {
            if (
                cycleNodes.containsKey(edges[i][0] - 1) &&
                cycleNodes.containsKey(edges[i][1] - 1)
            ) {
                return edges[i];
            }
        }

        return new int[] {}; // This line should theoretically never be reached
    }
}
