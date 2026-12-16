package leetcode.trees.lc_3558_number_of_ways_to_assign_edge_weights_i.java;

// Problem: Number of Ways to Assign Edge Weights I
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-ways-to-assign-edge-weights-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3558 - Number of Ways to Assign Edge Weights I (Medium)
 *
 * There is an undirected tree with n nodes labeled from 1 to n, rooted at node 1. The tree is represented
 * by a 2D integer array edges of length n - 1, where edges[i] = [u_i, v_i] indicates that there is an edge
 * between nodes u_i and v_i.
 *
 * Initially, all edges have a weight of 0. You must assign each edge a weight of either 1 or 2.
 *
 * The cost of a path between any two nodes u and v is the total weight of all edges in the path connecting them.
 *
 * Select any one node x at the maximum depth. Return the number of ways to assign edge weights in the path
 * from node 1 to x such that its total cost is odd.
 *
 * Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Note: Ignore all edges not in the path from node 1 to x.
 *
 * Example 1:
 *
 * Input: edges = [[1,2]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * - The path from Node 1 to Node 2 consists of one edge (1 -> 2).
 *
 * - Assigning weight 1 makes the cost odd, while 2 makes it even. Thus, the number of valid assignments is 1.
 *
 * Example 2:
 *
 * Input: edges = [[1,2],[1,3],[3,4],[3,5]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The maximum depth is 2, with nodes 4 and 5 at the same depth. Either node can be selected for processing.
 *
 * - For example, the path from Node 1 to Node 4 consists of two edges (1 -> 3 and 3 -> 4).
 *
 * - Assigning weights (1,2) or (2,1) results in an odd cost. Thus, the number of valid assignments is 2.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i] == [u_i, v_i]
 *
 * - 1 <= u_i, v_i <= n
 *
 * - edges represents a valid tree.
 */
public class Solution3558_NumberOfWaysToAssignEdgeWeightsI_Approach1 {

    private static final int MOD = 1_000_000_007;

    private int qpow(int x, int y) {
        long res = 1;
        long base = x;
        while (y > 0) {
            if ((y & 1) == 1) {
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            y >>= 1;
        }
        return (int) res;
    }

    private int dfs(List<List<Integer>> g, int x, int f) {
        int maxDep = 0;
        for (int y : g.get(x)) {
            if (y == f) continue;
            maxDep = Math.max(maxDep, dfs(g, y, x) + 1);
        }
        return maxDep;
    }

    public int assignEdgeWeights(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            g.add(new ArrayList<>());
        }
        for (int[] e : edges) {
            int u = e[0];
            int v = e[1];
            g.get(u).add(v);
            g.get(v).add(u);
        }
        int maxDep = dfs(g, 1, 0);
        return qpow(2, maxDep - 1);
    }
}
