package leetcode.trees.lc_3241_time_taken_to_mark_all_nodes.java;

// Problem: Time Taken to Mark All Nodes
// Approach 2/2: Graph - 100%
// Source: https://leetcode.com/problems/time-taken-to-mark-all-nodes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3241 - Time Taken to Mark All Nodes (Hard)
 *
 * There exists an undirected tree with n nodes numbered 0 to n - 1. You are given a 2D integer array edges
 * of length n - 1, where edges[i] = [u_i, v_i] indicates that there is an edge between nodes u_i and v_i in
 * the tree.
 *
 * Initially, all nodes are unmarked. For each node i:
 *
 * - If i is odd, the node will get marked at time x if there is at least one node adjacent to it which was
 * marked at time x - 1.
 *
 * - If i is even, the node will get marked at time x if there is at least one node adjacent to it which was
 * marked at time x - 2.
 *
 * Return an array times where times[i] is the time when all nodes get marked in the tree, if you mark node
 * i at time t = 0.
 *
 * Note that the answer for each times[i] is independent, i.e. when you mark node i all other nodes are unmarked.
 *
 * Example 1:
 *
 * Input: edges = [[0,1],[0,2]]
 *
 * Output: [2,4,3]
 *
 * Explanation:
 *
 * - For i = 0:
 *
 * - Node 1 is marked at t = 1, and Node 2 at t = 2.
 *
 * - For i = 1:
 *
 * - Node 0 is marked at t = 2, and Node 2 at t = 4.
 *
 * - For i = 2:
 *
 * - Node 0 is marked at t = 2, and Node 1 at t = 3.
 *
 * Example 2:
 *
 * Input: edges = [[0,1]]
 *
 * Output: [1,2]
 *
 * Explanation:
 *
 * - For i = 0:
 *
 * - Node 1 is marked at t = 1.
 *
 * - For i = 1:
 *
 * - Node 0 is marked at t = 2.
 *
 * Example 3:
 *
 * Input: edges = [[2,4],[0,1],[2,3],[0,2]]
 *
 * Output: [4,6,3,5,5]
 *
 * Explanation:
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 2
 *
 * - 0 <= edges[i][0], edges[i][1] <= n - 1
 *
 * - The input is generated such that edges represents a valid tree.
 */
public class Solution3241_TimeTakenToMarkAllNodes_Approach2 {
    public int[] timeTaken(int[][] edges) {
        int n = edges.length + 1;
        int[] head = new int[n];
        java.util.Arrays.fill(head, -1);

        int[] to = new int[2 * (n - 1)];
        int[] next = new int[2 * (n - 1)];
        int idx = 0;

        for (int[] e : edges) {
            to[idx] = e[1];
            next[idx] = head[e[0]];
            head[e[0]] = idx++;

            to[idx] = e[0];
            next[idx] = head[e[1]];
            head[e[1]] = idx++;
        }

        int[] down1 = new int[n];
        int[] down2 = new int[n];
        int[] up = new int[n];

        dfs1(0, -1, head, to, next, down1, down2);

        dfs2(0, -1, head, to, next, down1, down2, up);

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = Math.max(down1[i], up[i]);
        }
        return ans;
    }

    private void dfs1(int u, int p, int[] head, int[] to, int[] next, int[] down1, int[] down2) {
        for (int i = head[u]; i != -1; i = next[i]) {
            int v = to[i];
            if (v == p) continue;

            dfs1(v, u, head, to, next, down1, down2);

            int cost = down1[v] + ((v % 2 == 0) ? 2 : 1);

            if (cost > down1[u]) {
                down2[u] = down1[u];
                down1[u] = cost;
            } else if (cost > down2[u]) {
                down2[u] = cost;
            }
        }
    }

    private void dfs2(int u, int p, int[] head, int[] to, int[] next, int[] down1, int[] down2, int[] up) {
        for (int i = head[u]; i != -1; i = next[i]) {
            int v = to[i];
            if (v == p) continue;

            int cost = down1[v] + ((v % 2 == 0) ? 2 : 1);

            int best = (down1[u] == cost) ? down2[u] : down1[u];

            up[v] = Math.max(up[u], best) + ((u % 2 == 0) ? 2 : 1);

            dfs2(v, u, head, to, next, down1, down2, up);
        }
    }
}
