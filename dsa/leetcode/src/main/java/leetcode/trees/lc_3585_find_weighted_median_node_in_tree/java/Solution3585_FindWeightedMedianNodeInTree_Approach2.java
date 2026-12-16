package leetcode.trees.lc_3585_find_weighted_median_node_in_tree.java;

// Problem: Find Weighted Median Node in Tree
// Approach 2/3: JAVA || Binary Lifting || Binary Search On Path || Kth Parent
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
public class Solution3585_FindWeightedMedianNodeInTree_Approach2 {
    List<int[]>[] adj;
    long[] depth;
    long[] dist;
    int LOG = 20;
    int[][] up;

    public int[] findMedian(int n, int[][] edges, int[][] queries) {
        adj = new ArrayList[n + 1];
        depth = new long[n + 1];
        dist = new long[n + 1];
        up = new int[n + 1][LOG];
        for (int i = 0; i <= n; i++)
            adj[i] = new ArrayList<>();

        for (int[] e : edges) {
            int u = e[0] + 1;
            int v = e[1] + 1;
            int w = e[2];
            adj[u].add(new int[] {v, w});
            adj[v].add(new int[] {u, w});
        }

        depth[1] = 1;
        dfs(1, 0);

        for (int j = 1; j < LOG; j++) {
            for (int i = 1; i <= n; i++) {
                int p = up[i][j - 1];
                up[i][j] = (p != 0) ? up[p][j - 1] : 0;
            }
        }

        int q = queries.length;
        int[] ans = new int[q];
        for (int i = 0; i < q; i++) {
            int u = queries[i][0] + 1;
            int v = queries[i][1] + 1;
            int lca = LCA(u, v);

            long totalW = dist[u] + dist[v] - 2 * dist[lca];
            long tar = (totalW + 1) / 2;
            long len = depth[u] + depth[v] - 2 * depth[lca];

            long low = 0, high = len;
            int x = v;

            while (low <= high) {
                long mid = (low + high) / 2;
                int mNode = getMNode(u, v, (int) mid, lca);
                if (mNode == -1) break; 

                long weight = dist[u] + dist[mNode] - 2 * dist[LCA(u, mNode)];
                if (weight >= tar) {
                    x = mNode;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            ans[i] = x - 1;
        }
        return ans;
    }

    void dfs(int node, int par) {
        up[node][0] = par;
        for (int[] e : adj[node]) {
            int nxt = e[0];
            int w = e[1];
            if (nxt != par) {
                depth[nxt] = depth[node] + 1;
                dist[nxt] = dist[node] + w;
                dfs(nxt, node);
            }
        }
    }

    int lift(int node, int k) {
        for (int j = LOG - 1; j >= 0; j--) {
            if (((k >> j) & 1) == 1) {
                node = up[node][j];
                if (node == 0) return -1; 
            }
        }
        return node;
    }

    int LCA(int u, int v) {
        if (depth[u] < depth[v]) {
            int tmp = u;
            u = v;
            v = tmp;
        }
        int diff = (int)(depth[u] - depth[v]);
        u = lift(u, diff);
        if (u == v) return u;
        for (int j = LOG - 1; j >= 0; j--) {
            if (up[u][j] != 0 && up[u][j] != up[v][j]) {
                u = up[u][j];
                v = up[v][j];
            }
        }
        return up[u][0];
    }

    int getMNode(int u, int v, int k, int lca) {
        int distU = (int)(depth[u] - depth[lca]);
        if (k <= distU) {
            return lift(u, k);
        } else {
            int distV = (int)(depth[v] - depth[lca]);
            int rem = distV - (k - distU);
            if (rem < 0) return -1; 
            return lift(v, rem);
        }
    }
}
