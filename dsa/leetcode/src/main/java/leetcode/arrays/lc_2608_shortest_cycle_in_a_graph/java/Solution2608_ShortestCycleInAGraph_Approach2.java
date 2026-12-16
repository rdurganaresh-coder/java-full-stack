package leetcode.arrays.lc_2608_shortest_cycle_in_a_graph.java;

// Problem: Shortest Cycle in a Graph
// Approach 2/2: 💡BFS | ✅Clean Code | Java
// Source: https://leetcode.com/problems/shortest-cycle-in-a-graph/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2608 - Shortest Cycle in a Graph (Hard)
 *
 * There is a bi-directional graph with n vertices, where each vertex is labeled from 0 to n - 1. The edges
 * in the graph are represented by a given 2D integer array edges, where edges[i] = [u_i, v_i] denotes an
 * edge between vertex u_i and vertex v_i. Every vertex pair is connected by at most one edge, and no vertex
 * has an edge to itself.
 *
 * Return the length of the shortest cycle in the graph. If no cycle exists, return -1.
 *
 * A cycle is a path that starts and ends at the same node, and each edge in the path is used only once.
 *
 * Example 1:
 *
 * Input: n = 7, edges = [[0,1],[1,2],[2,0],[3,4],[4,5],[5,6],[6,3]]
 * Output: 3
 * Explanation: The cycle with the smallest length is : 0 -> 1 -> 2 -> 0
 *
 * Example 2:
 *
 * Input: n = 4, edges = [[0,1],[0,2]]
 * Output: -1
 * Explanation: There are no cycles in this graph.
 *
 * Constraints:
 *
 * - 2 <= n <= 1000
 *
 * - 1 <= edges.length <= 1000
 *
 * - edges[i].length == 2
 *
 * - 0 <= u_i, v_i < n
 *
 * - u_i != v_i
 *
 * - There are no repeated edges.
 */
public class Solution2608_ShortestCycleInAGraph_Approach2 {
    int max = Integer.MAX_VALUE; 
    
    class Pair {
        int node, parent;
        Pair(int node, int parent) {
            this.node = node;
            this.parent = parent;
        }
    };

    public int findShortestCycle(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        for (int i = 0; i < n; i++) {
            BFS(graph, i, n);
        }

        return max == Integer.MAX_VALUE ? -1 : max;
    }

    public void BFS(List<List<Integer>> graph, int start, int n) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(start, -1));
        dist[start] = 0;

        while (!q.isEmpty()) {
            Pair p = q.poll();
            int node = p.node, parent = p.parent;

            for (int nbr : graph.get(node)) {
                if (nbr == parent) continue;

                if (dist[nbr] == -1) { 
                    dist[nbr] = dist[node] + 1;
                    q.add(new Pair(nbr, node));
                } else { 
                    max = Math.min(max, dist[node] + dist[nbr] + 1);
                }
            }
        }
    }
}
