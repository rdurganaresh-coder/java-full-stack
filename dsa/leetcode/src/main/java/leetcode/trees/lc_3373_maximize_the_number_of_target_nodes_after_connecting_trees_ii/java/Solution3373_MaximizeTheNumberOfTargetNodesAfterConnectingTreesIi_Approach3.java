package leetcode.trees.lc_3373_maximize_the_number_of_target_nodes_after_connecting_trees_ii.java;

// Problem: Maximize the Number of Target Nodes After Connecting Trees II
// Approach 3/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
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
public class Solution3373_MaximizeTheNumberOfTargetNodesAfterConnectingTreesIi_Approach3 {
    int evenA = 0, oddA = 0, evenB = 0, oddB = 0;

    private List<List<Integer>> buildList(List<List<Integer>> edges) {
        int n = edges.size() + 1;
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> e : edges) {
            adj.get(e.get(0)).add(e.get(1));
            adj.get(e.get(1)).add(e.get(0));
        }
        return adj;
    }

    private void bfsColor(List<List<Integer>> adj, int[] color, boolean isA) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        color[0] = 0;

        while (!queue.isEmpty()) {
            int u = queue.poll();
            if (color[u] == 0) {
                if (isA) evenA++;
                else evenB++;
            } else {
                if (isA) oddA++;
                else oddB++;
            }

            for (int v : adj.get(u)) {
                if (color[v] == -1) {
                    color[v] = color[u] ^ 1;
                    queue.add(v);
                }
            }
        }
    }

    public List<Integer> maxTargetNodes(List<List<Integer>> edges1, List<List<Integer>> edges2) {
        List<List<Integer>> adjA = buildList(edges1);
        List<List<Integer>> adjB = buildList(edges2);
        int n = adjA.size(), m = adjB.size();
        int[] colorA = new int[n];
        int[] colorB = new int[m];
        Arrays.fill(colorA, -1);
        Arrays.fill(colorB, -1);

        evenA = oddA = evenB = oddB = 0;
        bfsColor(adjA, colorA, true);
        bfsColor(adjB, colorB, false);

        int maxiB = Math.max(evenB, oddB);
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            res.add((colorA[i] == 0 ? evenA : oddA) + maxiB);
        }
        return res;
    }
}
