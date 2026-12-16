package leetcode.trees.lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii.java;

// Problem: Maximize the Number of Target Nodes After Connecting Trees II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3373 - Maximize the Number of Target Nodes After Connecting Trees II (Hard)
 *
 * There exist two undirected trees with n and m nodes, labeled from [0, n - 1] and [0, m - 1], respectively.
 *
 * You are given two 2D integer arrays edges1 and edges2 of lengths n - 1 and m - 1, respectively, where
 * edges1[i] = [a_i, b_i] indicates that there is an edge between nodes a_i and b_i in the first tree and
 * edges2[i] = [u_i, v_i] indicates that there is an edge between nodes u_i and v_i in the second tree.
 *
 * Node u is target to node v if the number of edges on the path from u to v is even. Note that a node is
 * always target to itself.
 *
 * Return an array of n integers answer, where answer[i] is the maximum possible number of nodes that are
 * target to node i of the first tree if you had to connect one node from the first tree to another node in
 * the second tree.
 *
 * Note that queries are independent from each other. That is, for every query you will remove the added
 * edge before proceeding to the next query.
 *
 * Example 1:
 *
 * Input: edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]]
 *
 * Output: [8,7,7,8,8]
 *
 * Explanation:
 *
 * - For i = 0, connect node 0 from the first tree to node 0 from the second tree.
 *
 * - For i = 1, connect node 1 from the first tree to node 4 from the second tree.
 *
 * - For i = 2, connect node 2 from the first tree to node 7 from the second tree.
 *
 * - For i = 3, connect node 3 from the first tree to node 0 from the second tree.
 *
 * - For i = 4, connect node 4 from the first tree to node 4 from the second tree.
 *
 * Example 2:
 *
 * Input: edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]]
 *
 * Output: [3,6,6,6,6]
 *
 * Explanation:
 *
 * For every i, connect node i of the first tree with any node of the second tree.
 *
 * Constraints:
 *
 * - 2 <= n, m <= 10^5
 *
 * - edges1.length == n - 1
 *
 * - edges2.length == m - 1
 *
 * - edges1[i].length == edges2[i].length == 2
 *
 * - edges1[i] = [a_i, b_i]
 *
 * - 0 <= a_i, b_i < n
 *
 * - edges2[i] = [u_i, v_i]
 *
 * - 0 <= u_i, v_i < m
 *
 * - The input is generated such that edges1 and edges2 represent valid trees.
 */
public class Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach1 {

    public int[] maxTargetNodes(int[][] edges1, int[][] edges2) {
        int n = edges1.length + 1, m = edges2.length + 1;
        int[] color1 = new int[n];
        int[] color2 = new int[m];
        int[] count1 = build(edges1, color1);
        int[] count2 = build(edges2, color2);
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = count1[color1[i]] + Math.max(count2[0], count2[1]);
        }
        return res;
    }

    private int[] build(int[][] edges, int[] color) {
        int n = edges.length + 1;
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            children.get(edge[0]).add(edge[1]);
            children.get(edge[1]).add(edge[0]);
        }
        int res = dfs(0, -1, 0, children, color);
        return new int[] { res, n - res };
    }

    private int dfs(
        int node,
        int parent,
        int depth,
        List<List<Integer>> children,
        int[] color
    ) {
        int res = 1 - (depth % 2);
        color[node] = depth % 2;
        for (int child : children.get(node)) {
            if (child == parent) {
                continue;
            }
            res += dfs(child, node, depth + 1, children, color);
        }
        return res;
    }
}
