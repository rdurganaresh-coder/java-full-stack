package leetcode.trees.lc_0783_minimum_distance_between_bst_nodes.java;

// Problem: Minimum Distance Between BST Nodes
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/minimum-distance-between-bst-nodes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #783 - Minimum Distance Between BST Nodes (Easy)
 *
 * Given the root of a Binary Search Tree (BST), return the minimum difference between the values of any two
 * different nodes in the tree.
 *
 * Example 1:
 *
 * Input: root = [4,2,6,1,3]
 * Output: 1
 *
 * Example 2:
 *
 * Input: root = [1,0,48,null,null,12,49]
 * Output: 1
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [2, 100].
 *
 * - 0 <= Node.val <= 10^5
 *
 * Note: This question is the same as 530: https://leetcode.com/problems/minimum-absolute-difference-in-bst/
 */
public class Solution0783_MinimumDistanceBetweenBstNodes {
    TreeNode prev = null;
    int res = Integer.MAX_VALUE;

    public int minDiffInBST(TreeNode root) {
        dfs(root);
        return res;
    }

    private void dfs(TreeNode node) {
        if (node == null) {
            return;
        }
        dfs(node.left);
        if (prev != null) {
            res = Math.min(res, node.val - prev.val);
        }
        prev = node;
        dfs(node.right);
    }
}
