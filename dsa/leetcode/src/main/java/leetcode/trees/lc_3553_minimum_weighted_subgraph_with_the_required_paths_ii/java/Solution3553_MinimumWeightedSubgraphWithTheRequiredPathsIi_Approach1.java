package leetcode.trees.lc_3553_minimum_weighted_subgraph_with_the_required_paths_ii.java;

// Problem: Minimum Weighted Subgraph With the Required Paths II
// Approach 1/3: 136ms Beats 100%(WITH PICTURE PROOF) | Simple Binary Lifting Template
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
public class Solution3553_MinimumWeightedSubgraphWithTheRequiredPathsIi_Approach1 {
    private int maxDepth = 0, maxPower = 0;
    private int[] depth, dist;
    private int[][] lift;
    private ArrayList<int[]>[] adj;
    public int[] minimumWeight(int[][] edges, int[][] queries) {
        int n = edges.length + 1, m = queries.length;
        lift = new int[16][n];
        depth = new int[n];
        dist = new int[n];
        adj = new ArrayList[n];
        for(int i = 0; i < n; ++i) adj[i] = new ArrayList<int[]>();
        for(int[] edge : edges) {
            int a = edge[0], b = edge[1], c = edge[2];
            adj[a].add(new int[] {b, c});
            adj[b].add(new int[] {a, c});
        }

        dfs(0, 0, 0); //calc depth and root-to-node distance for each node
        initLifting(n); //set up lifting array

        int[] ans = new int[m];
        for(int i = 0; i < m; ++i) {
            int a = queries[i][0], b = queries[i][1], c = queries[i][2];
            ans[i] = dist[a] + dist[b] + dist[c] - dist[lca(a, b)] - dist[lca(b, c)] - dist[lca(c, a)];
        }
        return ans;
    }
    private void initLifting(int n) {
        //standard binary lifting, lift[i][j] = the (2^i)th ancestor of node j
        for(int i = 1; (1 << i) <= maxDepth; ++i) {
            maxPower++;
            for(int j = 0; j < n; ++j) lift[i][j] = lift[i - 1][lift[i - 1][j]];
        }
    }
    private void dfs(int index, int prev, int d) {
        if(d > maxDepth) maxDepth = d; //track total max depth
        depth[index] = d; //track each node's depth
        lift[0][index] = prev; //set this node's 1st ancestor to it's parent 
        for(int[] next : adj[index]) {
            int a = next[0];
            if(a == prev) continue;
            dist[a] = dist[index] + next[1]; //track root to node weight sum
            dfs(a, index, d + 1);
        }
    }
    private int lca(int a, int b) { //Lowest Common Ancestor of nodes a and b
        int diff = depth[a] - depth[b];
        if(diff < 0) { //always make a the lower node and b the higher node for simplicity
            int temp = a;
            a = b;
            b = temp;
            diff = -diff;
        }
        //set a to it's ancestor with the same depth as b
        for(int i = 0; diff > 0; ++i) {
            if((diff & 1) == 1) a = lift[i][a];
            diff >>= 1;
        }
        if(a == b) return b; //if b is an ancestor of a, return early

        //if their (2^i)th ancestor differs, we can safely set a and b to their respective (2^i)th ancestor
        for(int i = maxPower; i >= 0; --i) {
            if(lift[i][a] != lift[i][b]) {
                a = lift[i][a];
                b = lift[i][b];
            }
        }
        return lift[0][a]; //we've found the ancestors of a and b which share the same parent, return the shared parent
    }
}
