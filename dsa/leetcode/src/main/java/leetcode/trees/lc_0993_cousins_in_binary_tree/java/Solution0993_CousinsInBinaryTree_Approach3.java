package leetcode.trees.lc_0993_cousins_in_binary_tree.java;

// Problem: Cousins in Binary Tree
// Approach 3/3: [Beats 100% 🔥] | Easiest Explanation and Code🌳 | Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/cousins-in-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #993 - Cousins in Binary Tree (Easy)
 *
 * Given the root of a binary tree with unique values and the values of two different nodes of the tree x
 * and y, return true if the nodes corresponding to the values x and y in the tree are cousins, or false
 * otherwise.
 *
 * Two nodes of a binary tree are cousins if they have the same depth with different parents.
 *
 * Note that in a binary tree, the root node is at the depth 0, and children of each depth k node are at the
 * depth k + 1.
 *
 * Example 1:
 *
 * Input: root = [1,2,3,4], x = 4, y = 3
 * Output: false
 *
 * Example 2:
 *
 * Input: root = [1,2,3,null,4,null,5], x = 5, y = 4
 * Output: true
 *
 * Example 3:
 *
 * Input: root = [1,2,3,null,4], x = 2, y = 3
 * Output: false
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [2, 100].
 *
 * - 1 <= Node.val <= 100
 *
 * - Each node has a unique value.
 *
 * - x != y
 *
 * - x and y are exist in the tree.
 */
public class Solution0993_CousinsInBinaryTree_Approach3 {
    public boolean isCousins(TreeNode root, int x, int y) {
        TreeNode xx = findNode(root, x);
        TreeNode yy = findNode(root, y);

        if (isSiblings(root, xx.val, yy.val)) return false;

        return level(root, xx.val, 0) == level(root, yy.val, 0);
    }

    TreeNode findNode(TreeNode node, int val) {
        if (node == null) return null;
        if (node.val == val) return node;

        TreeNode left = findNode(node.left, val);
        if (left != null) return left;

        return findNode(node.right, val);
    }

    boolean isSiblings(TreeNode node, int x, int y) {
        if (node == null) return false;

        if (node.left != null && node.right != null) {
            if ((node.left.val == x && node.right.val == y) ||
                (node.left.val == y && node.right.val == x)) return true;
        }

        return isSiblings(node.left, x, y) || isSiblings(node.right, x, y);
    }

    int level(TreeNode node, int val, int l) {
        if (node == null) return 0;
        if (node.val == val) return l;

        int left = level(node.left, val, l + 1);
        if (left != 0) return left;

        return level(node.right, val, l + 1);
    }
}
