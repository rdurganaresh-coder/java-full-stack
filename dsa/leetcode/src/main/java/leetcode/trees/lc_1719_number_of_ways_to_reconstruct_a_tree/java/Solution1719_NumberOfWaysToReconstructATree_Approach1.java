package leetcode.trees.lc_1719_number_of_ways_to_reconstruct_a_tree.java;

// Problem: Number Of Ways To Reconstruct A Tree
// Approach 1/2: Iterative Degree calculation solution. Intuitive. Easy to understand
// Source: https://leetcode.com/problems/number-of-ways-to-reconstruct-a-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1719 - Number Of Ways To Reconstruct A Tree (Hard)
 *
 * You are given an array pairs, where pairs[i] = [x_i, y_i], and:
 *
 * - There are no duplicates.
 *
 * - x_i < y_i
 *
 * Let ways be the number of rooted trees that satisfy the following conditions:
 *
 * - The tree consists of nodes whose values appeared in pairs.
 *
 * - A pair [x_i, y_i] exists in pairs if and only if x_i is an ancestor of y_i or y_i is an ancestor of x_i.
 *
 * - Note: the tree does not have to be a binary tree.
 *
 * Two ways are considered to be different if there is at least one node that has different parents in both ways.
 *
 * Return:
 *
 * - 0 if ways == 0
 *
 * - 1 if ways == 1
 *
 * - 2 if ways > 1
 *
 * A rooted tree is a tree that has a single root node, and all edges are oriented to be outgoing from the root.
 *
 * An ancestor of a node is any node on the path from the root to that node (excluding the node itself). The
 * root has no ancestors.
 *
 * Example 1:
 *
 * Input: pairs = [[1,2],[2,3]]
 * Output: 1
 * Explanation: There is exactly one valid rooted tree, which is shown in the above figure.
 *
 * Example 2:
 *
 * Input: pairs = [[1,2],[2,3],[1,3]]
 * Output: 2
 * Explanation: There are multiple valid rooted trees. Three of them are shown in the above figures.
 *
 * Example 3:
 *
 * Input: pairs = [[1,2],[2,3],[2,4],[1,5]]
 * Output: 0
 * Explanation: There are no valid rooted trees.
 *
 * Constraints:
 *
 * - 1 <= pairs.length <= 10^5
 *
 * - 1 <= x_i < y_i <= 500
 *
 * - The elements in pairs are unique.
 */
public class Solution1719_NumberOfWaysToReconstructATree_Approach1 {
    public int checkWays(int[][] pairs) {
        Map<Integer, Set<Integer>> graph = new HashMap<>();
        
        for (int[] pair : pairs) {
            graph.putIfAbsent(pair[0], new HashSet<>());
            graph.putIfAbsent(pair[1], new HashSet<>());
            graph.get(pair[0]).add(pair[1]);
            graph.get(pair[1]).add(pair[0]);
        }

        int root = -1;
        int n = graph.size();
        for (int node : graph.keySet()) {
            if (graph.get(node).size() == n - 1) {
                root = node;
                break;
            }
        }

        if (root == -1) return 0;

        int result = 1;

        for (int node : graph.keySet()) {
            if (node == root) continue;

            int parent = -1;
            int parentDegree = Integer.MAX_VALUE;

            for (int neighbor : graph.get(node)) {
                if (graph.get(neighbor).size() >= graph.get(node).size() && graph.get(neighbor).size() < parentDegree) {
                    parent = neighbor;
                    parentDegree = graph.get(neighbor).size();
                }
            }

            if (parent == -1) return 0;

            for (int neighbor : graph.get(node)) {
                if (neighbor == parent) continue;
                if (!graph.get(parent).contains(neighbor)) return 0;
            }

            if (graph.get(parent).size() == graph.get(node).size()) {
                result = 2;
            }
        }

        return result;
    }
}
