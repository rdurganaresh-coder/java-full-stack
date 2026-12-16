package leetcode.trees.lc_3593_minimum_increments_to_equalize_leaf_paths.java;

// Problem: Minimum Increments to Equalize Leaf Paths
// Approach 1/3: Explanation With Example ||Optimal || Easy Approach || Beats 100%|| C++|| Java|| Python 
// Source: https://leetcode.com/problems/minimum-increments-to-equalize-leaf-paths/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3593 - Minimum Increments to Equalize Leaf Paths (Medium)
 *
 * You are given an integer n and an undirected tree rooted at node 0 with n nodes numbered from 0 to n - 1.
 * This is represented by a 2D array edges of length n - 1, where edges[i] = [u_i, v_i] indicates an edge
 * from node u_i to v_i .
 *
 * Each node i has an associated cost given by cost[i], representing the cost to traverse that node.
 *
 * The score of a path is defined as the sum of the costs of all nodes along the path.
 *
 * Your goal is to make the scores of all root-to-leaf paths equal by increasing the cost of any number of
 * nodes by any non-negative amount.
 *
 * Return the minimum number of nodes whose cost must be increased to make all root-to-leaf path scores equal.
 *
 * Example 1:
 *
 * Input: n = 3, edges = [[0,1],[0,2]], cost = [2,1,3]
 *
 * Output: 1
 *
 * Explanation:
 *
 * There are two root-to-leaf paths:
 *
 * - Path 0 -> 1 has a score of 2 + 1 = 3.
 *
 * - Path 0 -> 2 has a score of 2 + 3 = 5.
 *
 * To make all root-to-leaf path scores equal to 5, increase the cost of node 1 by 2.
 *
 * Only one node is increased, so the output is 1.
 *
 * Example 2:
 *
 * Input: n = 3, edges = [[0,1],[1,2]], cost = [5,1,4]
 *
 * Output: 0
 *
 * Explanation:
 *
 * There is only one root-to-leaf path:
 *
 * -
 *
 * Path 0 -> 1 -> 2 has a score of 5 + 1 + 4 = 10.
 *
 * Since only one root-to-leaf path exists, all path costs are trivially equal, and the output is 0.
 *
 * Example 3:
 *
 * Input: n = 5, edges = [[0,4],[0,1],[1,2],[1,3]], cost = [3,4,1,1,7]
 *
 * Output: 1
 *
 * Explanation:
 *
 * There are three root-to-leaf paths:
 *
 * - Path 0 -> 4 has a score of 3 + 7 = 10.
 *
 * - Path 0 -> 1 -> 2 has a score of 3 + 4 + 1 = 8.
 *
 * - Path 0 -> 1 -> 3 has a score of 3 + 4 + 1 = 8.
 *
 * To make all root-to-leaf path scores equal to 10, increase the cost of node 1 by 2. Thus, the output is 1.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i] == [u_i, v_i]
 *
 * - 0 <= u_i, v_i < n
 *
 * - cost.length == n
 *
 * - 1 <= cost[i] <= 10^9
 *
 * - The input is generated such that edges represents a valid tree.
 */
public class Solution3593_MinimumIncrementsToEqualizeLeafPaths_Approach1 {
    public int minIncrease(int n, int[][] edges, int[] cost) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        long[] sum = new long[n];
        sum[0] = cost[0];

        dfs1(0, -1, adj, cost, sum);

        long target = Long.MIN_VALUE;
        for (int u = 0; u < n; u++) {
            boolean isLeaf = (u == 0 ? adj.get(u).size() == 0 : adj.get(u).size() == 1);
            if (isLeaf) target = Math.max(target, sum[u]);
        }

        int[] arr = new int[n];
        dfs2(0, -1, adj, sum, target, arr);

        int[] ans = new int[1];
        dfs3(0, -1, adj, arr, ans);
        return ans[0];
    }

    void dfs1(int u, int p, List<List<Integer>> adj, int[] cost, long[] sum) {
        for (int v : adj.get(u)) {
            if (v == p) continue;
            sum[v] = sum[u] + cost[v];
            dfs1(v, u, adj, cost, sum);
        }
    }

    int dfs2(int u, int p, List<List<Integer>> adj, long[] sum, long target, int[] arr) {
        boolean isLeaf = true;
        int mini = Integer.MAX_VALUE;
        for (int v : adj.get(u)) {
            if (v == p) continue;
            isLeaf = false;
            mini = Math.min(mini, dfs2(v, u, adj, sum, target, arr));
        }
        if (isLeaf) mini = (int)(target - sum[u]);
        arr[u] = mini;
        return mini;
    }

    void dfs3(int u, int p, List<List<Integer>> adj, int[] arr, int[] ans) {
        int parent = p == -1 ? 0 : arr[p];
        if (arr[u] > parent) ans[0]++;
        for (int v : adj.get(u)) {
            if (v != p) dfs3(v, u, adj, arr, ans);
        }
    }
}
