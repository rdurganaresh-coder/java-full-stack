package leetcode.graphs.lc_2203_minimum_weighted_subgraph_with_the_required_paths.java;

// Problem: Minimum Weighted Subgraph With the Required Paths
// Approach 2/3: Minimum Weighted Subgraph With the Required Paths
// Source: https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2203 - Minimum Weighted Subgraph With the Required Paths (Hard)
 *
 * You are given an integer n denoting the number of nodes of a weighted directed graph. The nodes are
 * numbered from 0 to n - 1.
 *
 * You are also given a 2D integer array edges where edges[i] = [from_i, to_i, weight_i] denotes that there
 * exists a directed edge from from_i to to_i with weight weight_i.
 *
 * Lastly, you are given three distinct integers src1, src2, and dest denoting three distinct nodes of the graph.
 *
 * Return the minimum weight of a subgraph of the graph such that it is possible to reach dest from both
 * src1 and src2 via a set of edges of this subgraph. In case such a subgraph does not exist, return -1.
 *
 * A subgraph is a graph whose vertices and edges are subsets of the original graph. The weight of a
 * subgraph is the sum of weights of its constituent edges.
 *
 * Example 1:
 *
 * Input: n = 6, edges = [[0,2,2],[0,5,6],[1,0,3],[1,4,5],[2,1,1],[2,3,3],[2,3,4],[3,4,2],[4,5,1]], src1 =
 * 0, src2 = 1, dest = 5
 * Output: 9
 * Explanation:
 * The above figure represents the input graph.
 * The blue edges represent one of the subgraphs that yield the optimal answer.
 * Note that the subgraph [[1,0,3],[0,5,6]] also yields the optimal answer. It is not possible to get a
 * subgraph with less weight satisfying all the constraints.
 *
 * Example 2:
 *
 * Input: n = 3, edges = [[0,1,1],[2,1,1]], src1 = 0, src2 = 1, dest = 2
 * Output: -1
 * Explanation:
 * The above figure represents the input graph.
 * It can be seen that there does not exist any path from node 1 to node 2, hence there are no subgraphs
 * satisfying all the constraints.
 *
 * Constraints:
 *
 * - 3 <= n <= 10^5
 *
 * - 0 <= edges.length <= 10^5
 *
 * - edges[i].length == 3
 *
 * - 0 <= from_i, to_i, src1, src2, dest <= n - 1
 *
 * - from_i != to_i
 *
 * - src1, src2, and dest are pairwise distinct.
 *
 * - 1 <= weight[i] <= 10^5
 */
public class Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach2 {

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static long[] dijkstra(int start, List<Edge>[] graph) {
        int n = graph.length;

        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>(Comparator.comparingLong(a -> a[1]));

        dist[start] = 0;
        pq.offer(new long[]{start, 0});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();

            int node = (int) curr[0];
            long d = curr[1];

            if (d != dist[node]) {
                continue;
            }

            for (Edge e : graph[node]) {
                long newDist = d + e.weight;

                if (newDist < dist[e.to]) {
                    dist[e.to] = newDist;
                    pq.offer(new long[]{e.to, newDist});
                }
            }
        }

        return dist;
    }

    public long minimumWeight(
        int n,
        int[][] edges,
        int src1,
        int src2,
        int dest
    ) {

        List<Edge>[] graph = new ArrayList[n];
        List<Edge>[] reverseGraph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
            reverseGraph[i] = new ArrayList<>();
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            graph[u].add(new Edge(v, w));

            // Reverse edge: v -> u
            reverseGraph[v].add(new Edge(u, w));
        }

        // src1 -> every node
        long[] dist1 = dijkstra(src1, graph);

        // src2 -> every node
        long[] dist2 = dijkstra(src2, graph);

        // every node -> dest
        // Equivalent to dest -> every node in reversed graph
        long[] dist3 = dijkstra(dest, reverseGraph);

        long answer = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {

            if (dist1[i] == Long.MAX_VALUE ||
                dist2[i] == Long.MAX_VALUE ||
                dist3[i] == Long.MAX_VALUE) {
                continue;
            }

            long total = dist1[i] + dist2[i] + dist3[i];

            answer = Math.min(answer, total);
        }

        return answer == Long.MAX_VALUE ? -1 : answer;
    }
}
