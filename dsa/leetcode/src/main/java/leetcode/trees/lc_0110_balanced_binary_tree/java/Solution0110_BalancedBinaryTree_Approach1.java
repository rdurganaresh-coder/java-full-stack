package leetcode.trees.lc_0110_balanced_binary_tree.java;

// Problem: Balanced Binary Tree
// Approach 1/3: Bottom-Up DFS - Sentinel Value Approach O(N) | Beats 100% [Multi kanguage]
// Source: https://leetcode.com/problems/balanced-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #110 - Balanced Binary Tree (Easy)
 *
 * Given a binary tree, determine if it is height-balanced.
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: true
 *
 * Example 2:
 *
 * Input: root = [1,2,2,3,3,null,null,4,4]
 * Output: false
 *
 * Example 3:
 *
 * Input: root = []
 * Output: true
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 5000].
 *
 * - -10^4 <= Node.val <= 10^4
 */
public class Solution0110_BalancedBinaryTree_Approach1 {
    public boolean isBalanced(TreeNode root) {
        return dfsHeight(root) != -1;
    }

    private int dfsHeight(TreeNode node) {
        if (node == null) return 0;

        int leftHeight = dfsHeight(node.left);
        if (leftHeight == -1) return -1;

        int rightHeight = dfsHeight(node.right);
        if (rightHeight == -1) return -1;

        if (Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        return 1 + Math.max(leftHeight, rightHeight);
    }
}
