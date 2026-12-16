package leetcode.graphs.lc_2203_minimum_weighted_subgraph_with_the_required_paths.java;

// Problem: Minimum Weighted Subgraph With the Required Paths
// Approach 1/3: Java Easy to Understand & Dijkstra based approach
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
public class Solution2203_MinimumWeightedSubgraphWithTheRequiredPaths_Approach1 {
    class Pair {
        int node;
        long weight;

        Pair(int node, long weight) {
            this.node = node;
            this.weight = weight;
        }
    }

    public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {
        List<List<Pair>> graph = new ArrayList<>();
        List<List<Pair>> revgraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
            revgraph.add(new ArrayList<>());
        }

        for (int edge[] : edges) {
            int src = edge[0];
            int desti = edge[1];
            int weight = edge[2];

            graph.get(src).add(new Pair(desti, weight));
            revgraph.get(desti).add(new Pair(src, weight));
        }

        long distanceFromsrc1[] = new long[n];
        long distanceFromsrc2[] = new long[n];
        long distanceFromDest[] = new long[n];

        Arrays.fill(distanceFromsrc1, Long.MAX_VALUE);
        Arrays.fill(distanceFromsrc2, Long.MAX_VALUE);
        Arrays.fill(distanceFromDest, Long.MAX_VALUE);

        dijkshtra(graph, src1, distanceFromsrc1);
        dijkshtra(graph, src2, distanceFromsrc2);
        dijkshtra(revgraph, dest, distanceFromDest);

        System.out.println(Arrays.toString(distanceFromsrc1));
        System.out.println(Arrays.toString(distanceFromsrc2));
        System.out.println(Arrays.toString(distanceFromDest));

        long ans = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (distanceFromsrc1[i] != Long.MAX_VALUE && distanceFromsrc2[i] != Long.MAX_VALUE
                    && distanceFromDest[i] != Long.MAX_VALUE) {
                long temp = distanceFromsrc1[i] + distanceFromsrc2[i] + distanceFromDest[i];
                ans = Math.min(ans, temp);
            }
        }

        return ans == Long.MAX_VALUE ? -1 : ans;
    }

    public void dijkshtra(List<List<Pair>> graph, int src, long ans[]) {
        int n = graph.size();
        int visited[] = new int[n];

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> {
            return Long.compare(a.weight, b.weight);
        });

        visited[src] = 1;
        pq.add(new Pair(src, 0));
        ans[src] = 0;

        while (pq.size() > 0) {
            Pair pair = pq.remove();

            if (ans[pair.node] < pair.weight) {
                continue;
            }

            for (Pair neigh : graph.get(pair.node)) {

                if (ans[neigh.node] > pair.weight + neigh.weight) {
                    ans[neigh.node] = pair.weight + neigh.weight;
                    pq.add(new Pair(neigh.node, pair.weight + neigh.weight));
                }
            }
        }
    }
}
