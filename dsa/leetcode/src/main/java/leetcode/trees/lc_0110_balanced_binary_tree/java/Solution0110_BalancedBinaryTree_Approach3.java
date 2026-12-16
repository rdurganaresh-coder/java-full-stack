package leetcode.trees.lc_0110_balanced_binary_tree.java;

// Problem: Balanced Binary Tree
// Approach 3/3: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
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
public class Solution0110_BalancedBinaryTree_Approach3 {
    public boolean isBalanced(TreeNode root) {
        return height(root) != -1;
    }

    private int height(TreeNode node) {
        if (node == null) return 0;  // Base case: empty tree has height 0

        // Recursively get the height of the left subtree
        int leftHeight = height(node.left);
        if (leftHeight == -1) return -1;  // If the left subtree is unbalanced, return -1

        // Recursively get the height of the right subtree
        int rightHeight = height(node.right);
        if (rightHeight == -1) return -1;  // If the right subtree is unbalanced, return -1

        // If the height difference between left and right subtrees is more than 1, return -1
        if (Math.abs(leftHeight - rightHeight) > 1) return -1;

        // Return the height of the current node
        return Math.max(leftHeight, rightHeight) + 1;
    }
}
