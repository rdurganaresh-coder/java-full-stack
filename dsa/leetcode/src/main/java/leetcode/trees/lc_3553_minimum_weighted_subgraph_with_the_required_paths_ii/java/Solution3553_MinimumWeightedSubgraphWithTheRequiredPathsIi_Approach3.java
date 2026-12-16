package leetcode.trees.lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii.java;

// Problem: Minimum Weighted Subgraph With the Required Paths II
// Approach 3/3: Binary Lifting JAVA
// Source: https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3553 - Minimum Weighted Subgraph With the Required Paths II (Hard)
 *
 * You are given an undirected weighted tree with n nodes, numbered from 0 to n - 1. It is represented by a
 * 2D integer array edges of length n - 1, where edges[i] = [u_i, v_i, w_i] indicates that there is an edge
 * between nodes u_i and v_i with weight w_i.
 *
 * Additionally, you are given a 2D integer array queries, where queries[j] = [src1_j, src2_j, dest_j].
 *
 * Return an array answer of length equal to queries.length, where answer[j] is the minimum total weight of
 * a subtree such that it is possible to reach dest_j from both src1_j and src2_j using edges in this
 * subtree.
 *
 * A subtree here is any connected subset of nodes and edges of the original tree forming a valid tree.
 *
 * Example 1:
 *
 * Input: edges = [[0,1,2],[1,2,3],[1,3,5],[1,4,4],[2,5,6]], queries = [[2,3,4],[0,2,5]]
 *
 * Output: [12,11]
 *
 * Explanation:
 *
 * The blue edges represent one of the subtrees that yield the optimal answer.
 *
 * -
 *
 * answer[0]: The total weight of the selected subtree that ensures a path from src1 = 2 and src2 = 3 to
 * dest = 4 is 3 + 5 + 4 = 12.
 *
 * -
 *
 * answer[1]: The total weight of the selected subtree that ensures a path from src1 = 0 and src2 = 2 to
 * dest = 5 is 2 + 3 + 6 = 11.
 *
 * Example 2:
 *
 * Input: edges = [[1,0,8],[0,2,7]], queries = [[0,1,2]]
 *
 * Output: [15]
 *
 * Explanation:
 *
 * - answer[0]: The total weight of the selected subtree that ensures a path from src1 = 0 and src2 = 1 to
 * dest = 2 is 8 + 7 = 15.
 *
 * Constraints:
 *
 * - 3 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 3
 *
 * - 0 <= u_i, v_i < n
 *
 * - 1 <= w_i <= 10^4
 *
 * - 1 <= queries.length <= 10^5
 *
 * - queries[j].length == 3
 *
 * - 0 <= src1_j, src2_j, dest_j < n
 *
 * - src1_j, src2_j, and dest_j are pairwise distinct.
 *
 * - The input is generated such that edges represents a valid tree.
 */
public class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach3 {
    private List<List<Pair>> adList;
    private int[] depth;
    private int[] sum;
    private int[][] dp;

    private void initialize(int[][] edges) {
        int n = edges.length + 1;

        this.adList = new ArrayList<>();
        this.depth = new int[n];
        this.sum = new int[n];
        this.dp = new int[n][18];

        for (int i = 0; i < n; i++) {
            this.adList.add(new ArrayList<>());
        }

         for (int[] edge : edges) {
            this.adList.get(edge[0]).add(new Pair(edge[1], edge[2]));
            this.adList.get(edge[1]).add(new Pair(edge[0], edge[2]));
        }

       
    }

    void dfs(int u, int dep, int s, int p) {
        this.depth[u] = dep;
        this.sum[u] = s;
        if (p != -1) {
            this.dp[u][0] = p;
        }
        for (int k = 0; k < 17; k++) {
            this.dp[u][k + 1] = this.dp[this.dp[u][k]][k];
        }

        for (Pair v : this.adList.get(u)) {
            if (v.first != p) {
                dfs(v.first, dep + 1, s + v.second, u);
            }
        }
    }

    private int LCA(int u, int v) {
        if (u == v) {
            return v;
        }
        int uDepth = depth[u];
        int vDepth = depth[v];

        int x = u;
        int y = v;
        if (uDepth > vDepth) {
            int temp = x;
            x = y;
            y = temp;
        }
        int diff = Math.abs(uDepth - vDepth);
        int bitPos = 0;
        while (diff > 0) {
            int b = diff & 1;
            if (b > 0) {
                y = this.dp[y][bitPos];
            }
            ++bitPos;
            diff >>= 1;
        }
        if (x == y) {
            return x;
        }
        for (int i = 17; i >= 0; i--) {
            if (this.dp[x][i] != this.dp[y][i]) {
                x = this.dp[x][i];
                y = this.dp[y][i];
            }
        }
        return this.dp[x][0];
    }
    private int sumBetweenNode(int u, int v) {
        if (u == v) {
            return 0;
        }
        int lca = LCA(u, v);
        return sum[u] + sum[v] - 2 * sum[lca];
    }
    public int[] minimumWeight(int[][] edges, int[][] queries) {
        int n = edges.length + 1;
        int m = queries.length;
        initialize(edges);
        dfs(0, 0, 0, -1);

        int[] solution = new int[m];

        for (int i = 0; i < m; i++) {
            int s1 = queries[i][0];
            int s2 = queries[i][1];
            int d = queries[i][2];

            int lca = LCA(s1, s2);
            int s = sumBetweenNode(s1, s2);
            int l1 = LCA(s1, d);
            int l2 = LCA(s2, d);

            if (l1 == l2) {
                s += sumBetweenNode(lca, d);
            } else if (l1 != lca) {
                s += sumBetweenNode(l1, d);
            } else if (l2 != lca) {
                s += sumBetweenNode(l2, d);
            }
            solution[i] = s;
        }
        return solution;
    }
}

class Pair {
    public int first;
    public int second;

    public Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}
