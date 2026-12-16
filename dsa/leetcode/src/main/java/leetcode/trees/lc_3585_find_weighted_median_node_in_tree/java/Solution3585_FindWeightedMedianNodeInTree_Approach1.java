package leetcode.trees.lc_3585_find_weighted_median_node_in_tree.java;

// Problem: Find Weighted Median Node in Tree
// Approach 1/3: 100% Beats | (C, C++, Python, Java, JS, Go, Swift, PHP) | Easy Sorting
// Source: https://leetcode.com/problems/find-weighted-median-node-in-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3585 - Find Weighted Median Node in Tree (Hard)
 *
 * You are given an integer n and an undirected, weighted tree rooted at node 0 with n nodes numbered from 0
 * to n - 1. This is represented by a 2D array edges of length n - 1, where edges[i] = [u_i, v_i, w_i]
 * indicates an edge from node u_i to v_i with weight w_i.
 *
 * The weighted median node is defined as the first node x on the path from u_i to v_i such that the sum of
 * edge weights from u_i to x is greater than or equal to half of the total path weight.
 *
 * You are given a 2D integer array queries. For each queries[j] = [u_j, v_j], determine the weighted median
 * node along the path from u_j to v_j.
 *
 * Return an array ans, where ans[j] is the node index of the weighted median for queries[j].
 *
 * Example 1:
 *
 * Input: n = 2, edges = [[0,1,7]], queries = [[1,0],[0,1]]
 *
 * Output: [0,1]
 *
 * Explanation:
 *
 * Query |
 * Path |
 * Edge
 *
 * 			Weights |
 * Total
 *
 * 			Path
 *
 * 			Weight |
 * Half |
 * Explanation |
 * Answer |
 *
 * [1, 0] |
 * 1 -> 0 |
 * [7] |
 * 7 |
 * 3.5 |
 * Sum from 1 -> 0 = 7 >= 3.5, median is node 0. |
 * 0 |
 *
 * [0, 1] |
 * 0 -> 1 |
 * [7] |
 * 7 |
 * 3.5 |
 * Sum from 0 -> 1 = 7 >= 3.5, median is node 1. |
 * 1 |
 *
 * Example 2:
 *
 * Input: n = 3, edges = [[0,1,2],[2,0,4]], queries = [[0,1],[2,0],[1,2]]
 *
 * Output: [1,0,2]
 *
 * Explanation:
 *
 * Query |
 * Path |
 * Edge
 *
 * 			Weights |
 * Total
 *
 * 			Path
 *
 * 			Weight |
 * Half |
 * Explanation |
 * Answer |
 *
 * [0, 1] |
 * 0 -> 1 |
 * [2] |
 * 2 |
 * 1 |
 * Sum from 0 -> 1 = 2 >= 1, median is node 1. |
 * 1 |
 *
 * [2, 0] |
 * 2 -> 0 |
 * [4] |
 * 4 |
 * 2 |
 * Sum from 2 -> 0 = 4 >= 2, median is node 0. |
 * 0 |
 *
 * [1, 2] |
 * 1 -> 0 -> 2 |
 * [2, 4] |
 * 6 |
 * 3 |
 * Sum from 1 -> 0 = 2 < 3.
 *
 * 			Sum from 1 -> 2 = 2 + 4 = 6 >= 3, median is node 2. |
 * 2 |
 *
 * Example 3:
 *
 * Input: n = 5, edges = [[0,1,2],[0,2,5],[1,3,1],[2,4,3]], queries = [[3,4],[1,2]]
 *
 * Output: [2,2]
 *
 * Explanation:
 *
 * Query |
 * Path |
 * Edge
 *
 * 			Weights |
 * Total
 *
 * 			Path
 *
 * 			Weight |
 * Half |
 * Explanation |
 * Answer |
 *
 * [3, 4] |
 * 3 -> 1 -> 0 -> 2 -> 4 |
 * [1, 2, 5, 3] |
 * 11 |
 * 5.5 |
 * Sum from 3 -> 1 = 1 < 5.5.
 *
 * 			Sum from 3 -> 0 = 1 + 2 = 3 < 5.5.
 *
 * 			Sum from 3 -> 2 = 1 + 2 + 5 = 8 >= 5.5, median is node 2. |
 * 2 |
 *
 * [1, 2] |
 * 1 -> 0 -> 2 |
 * [2, 5] |
 * 7 |
 * 3.5 |
 *
 * Sum from 1 -> 0 = 2 < 3.5.
 *
 * 			Sum from 1 -> 2 = 2 + 5 = 7 >= 3.5, median is node 2.
 *
 *  |
 * 2 |
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i] == [u_i, v_i, w_i]
 *
 * - 0 <= u_i, v_i < n
 *
 * - 1 <= w_i <= 10^9
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[j] == [u_j, v_j]
 *
 * - 0 <= u_j, v_j < n
 *
 * - The input is generated such that edges represents a valid tree.
 */
public class Solution3585_FindWeightedMedianNodeInTree_Approach1 {
    private static final int LOG = 18;
    private List<int[]>[] tree;
    private int[][] parent;
    private long[] costs;
    private int[] depth;

    private void dfs(int node, int par, long curCost, int dep) {
        parent[node][0] = par;
        costs[node] = curCost;
        depth[node] = dep;
        for (int[] edge : tree[node]) {
            int adj = edge[0], cost = edge[1];
            if (adj != par) {
                dfs(adj, node, curCost + cost, dep + 1);
            }
        }
    }

    private int findLCA(int u, int v) {
        if (depth[u] < depth[v]) {
            int temp = u; u = v; v = temp;
        }
        int diff = depth[u] - depth[v];
        for (int k = 0; k < LOG; k++) {
            if ((diff & (1 << k)) != 0) {
                u = parent[u][k];
            }
        }
        if (u == v) return u;
        for (int k = LOG - 1; k >= 0; k--) {
            if (parent[u][k] != parent[v][k]) {
                u = parent[u][k];
                v = parent[v][k];
            }
        }
        return parent[u][0];
    }

    private int getKthAncestor(int node, int k) {
        for (int j = 0; j < LOG; j++) {
            if ((k & (1 << j)) != 0) {
                node = parent[node][j];
                if (node == -1) break;
            }
        }
        return node;
    }

    private int findBetween(int u, int lca, long totalCost, boolean less) {
        int low = 0, high = depth[u] - depth[lca];
        int ans = u;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int x = getKthAncestor(u, mid);
            long dist = costs[u] - costs[x];
            if (!less) {
                if (2 * dist >= totalCost) {
                    ans = x;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            } else {
                if (2 * dist <= totalCost) {
                    ans = x;
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }
        return ans;
    }

    @SuppressWarnings("unchecked")
    public int[] findMedian(int n, int[][] edges, int[][] queries) {
        tree = new ArrayList[n];
        for (int i = 0; i < n; i++) tree[i] = new ArrayList<>();
        for (int[] e : edges) {
            tree[e[0]].add(new int[]{e[1], e[2]});
            tree[e[1]].add(new int[]{e[0], e[2]});
        }

        parent = new int[n][LOG];
        for (int[] row : parent) Arrays.fill(row, -1);
        costs = new long[n];
        depth = new int[n];

        dfs(0, -1, 0L, 0);

        for (int j = 1; j < LOG; j++) {
            for (int i = 0; i < n; i++) {
                int curPar = parent[i][j - 1];
                if (curPar != -1) {
                    parent[i][j] = parent[curPar][j - 1];
                }
            }
        }

        int[] ans = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int u = queries[q][0], v = queries[q][1];
            int lca = findLCA(u, v);
            long totalCost = costs[u] + costs[v] - 2 * costs[lca];

            if (costs[u] == costs[v]) {
                ans[q] = lca;
            } else if (costs[u] > costs[v]) {
                ans[q] = findBetween(u, lca, totalCost, false);
            } else {
                ans[q] = findBetween(v, lca, totalCost, true);
            }
        }
        return ans;
    }
}
