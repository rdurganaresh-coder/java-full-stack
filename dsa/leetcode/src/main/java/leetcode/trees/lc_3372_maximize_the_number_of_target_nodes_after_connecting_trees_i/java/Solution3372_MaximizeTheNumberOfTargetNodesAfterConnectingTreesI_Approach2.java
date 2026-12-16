package leetcode.trees.lc_3372_maximize_the_number_of_target_nodes_after_connecting_trees_i.java;

// Problem: Maximize the Number of Target Nodes After Connecting Trees I
// Approach 2/3: Using DFS |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java]
// Source: https://leetcode.com/problems/maximize-the-number-of-target-nodes-after-connecting-trees-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3372 - Maximize the Number of Target Nodes After Connecting Trees I (Medium)
 *
 * There exist two undirected trees with n and m nodes, with distinct labels in ranges [0, n - 1] and [0, m
 * - 1], respectively.
 *
 * You are given two 2D integer arrays edges1 and edges2 of lengths n - 1 and m - 1, respectively, where
 * edges1[i] = [a_i, b_i] indicates that there is an edge between nodes a_i and b_i in the first tree and
 * edges2[i] = [u_i, v_i] indicates that there is an edge between nodes u_i and v_i in the second tree. You
 * are also given an integer k.
 *
 * Node u is target to node v if the number of edges on the path from u to v is less than or equal to k.
 * Note that a node is always target to itself.
 *
 * Return an array of n integers answer, where answer[i] is the maximum possible number of nodes target to
 * node i of the first tree if you have to connect one node from the first tree to another node in the
 * second tree.
 *
 * Note that queries are independent from each other. That is, for every query you will remove the added
 * edge before proceeding to the next query.
 *
 * Example 1:
 *
 * Input: edges1 = [[0,1],[0,2],[2,3],[2,4]], edges2 = [[0,1],[0,2],[0,3],[2,7],[1,4],[4,5],[4,6]], k = 2
 *
 * Output: [9,7,9,8,8]
 *
 * Explanation:
 *
 * - For i = 0, connect node 0 from the first tree to node 0 from the second tree.
 *
 * - For i = 1, connect node 1 from the first tree to node 0 from the second tree.
 *
 * - For i = 2, connect node 2 from the first tree to node 4 from the second tree.
 *
 * - For i = 3, connect node 3 from the first tree to node 4 from the second tree.
 *
 * - For i = 4, connect node 4 from the first tree to node 4 from the second tree.
 *
 * Example 2:
 *
 * Input: edges1 = [[0,1],[0,2],[0,3],[0,4]], edges2 = [[0,1],[1,2],[2,3]], k = 1
 *
 * Output: [6,3,3,3,3]
 *
 * Explanation:
 *
 * For every i, connect node i of the first tree with any node of the second tree.
 *
 * Constraints:
 *
 * - 2 <= n, m <= 1000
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
 *
 * - 0 <= k <= 1000
 */
public class Solution3372_MaximizeTheNumberOfTargetNodesAfterConnectingTreesI_Approach2 {
    private List<List<Integer>> buildList(int[][] edges) {
        int n = edges.length + 1;
        List<List<Integer>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        return adj;
    }
}
