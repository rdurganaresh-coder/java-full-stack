package leetcode.graphs.lc_0310_minimum_height_trees.java;

// Problem: Minimum Height Trees
// Approach 2/2: ✅Detailed intuitive solution | Best Explanation | Dry Run | Hinglish solution | BFS | Topo Sort
// Source: https://leetcode.com/problems/minimum-height-trees/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #310 - Minimum Height Trees (Medium)
 *
 * A tree is an undirected graph in which any two vertices are connected by exactly one path. In other
 * words, any connected graph without simple cycles is a tree.
 *
 * Given a tree of n nodes labelled from 0 to n - 1, and an array of n - 1 edges where edges[i] = [a_i, b_i]
 * indicates that there is an undirected edge between the two nodes a_i and b_i in the tree, you can choose
 * any node of the tree as the root. When you select a node x as the root, the result tree has height h.
 * Among all possible rooted trees, those with minimum height (i.e. min(h))  are called minimum height trees
 * (MHTs).
 *
 * Return a list of all MHTs' root labels. You can return the answer in any order.
 *
 * The height of a rooted tree is the number of edges on the longest downward path between the root and a leaf.
 *
 * Example 1:
 *
 * Input: n = 4, edges = [[1,0],[1,2],[1,3]]
 * Output: [1]
 * Explanation: As shown, the height of the tree is 1 when the root is the node with label 1 which is the
 * only MHT.
 *
 * Example 2:
 *
 * Input: n = 6, edges = [[3,0],[3,1],[3,2],[3,4],[5,4]]
 * Output: [3,4]
 *
 * Constraints:
 *
 * - 1 <= n <= 2 * 10^4
 *
 * - edges.length == n - 1
 *
 * - 0 <= a_i, b_i < n
 *
 * - a_i != b_i
 *
 * - All the pairs (a_i, b_i) are distinct.
 *
 * - The given input is guaranteed to be a tree and there will be no repeated edges.
 */
public class Solution0310_MinimumHeightTrees_Approach2 {
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {

        // Edge case: single node
        if (n == 1) {
            return Arrays.asList(0);
        }

        // Adjacency list
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Degree (indegree in this context)
        int[] degree = new int[n];

        // Build graph
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
            degree[u]++;
            degree[v]++;
        }

        // Queue for leaf nodes
        Queue<Integer> queue = new LinkedList<>();

        // Push all initial leaf nodes
        for (int i = 0; i < n; i++) {
            if (degree[i] == 1) {
                queue.offer(i);
            }
        }

        int nodes = n;

        // Trim leaves level by level
        while (nodes > 2) {
            int size = queue.size();
            nodes -= size;

            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                for (int neighbor : adj.get(curr)) {
                    degree[neighbor]--;

                    // If it becomes a leaf
                    if (degree[neighbor] == 1) {
                        queue.offer(neighbor);
                    }
                }
            }
        }

        // Remaining nodes are roots of MHTs
        List<Integer> ans = new ArrayList<>();
        while (!queue.isEmpty()) {
            ans.add(queue.poll());
        }

        return ans;
    }
}
