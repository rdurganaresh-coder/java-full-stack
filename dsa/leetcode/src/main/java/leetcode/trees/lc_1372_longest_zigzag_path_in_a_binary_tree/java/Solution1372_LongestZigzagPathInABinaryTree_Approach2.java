package leetcode.trees.lc_1372_longest_zigzag_path_in_a_binary_tree.java;

// Problem: Longest ZigZag Path in a Binary Tree
// Approach 2/2: Detailed Guide using DFS | O(n) | C++ & others ✔️
// Source: https://leetcode.com/problems/longest-zigzag-path-in-a-binary-tree/

import java.util.*;

/**
 * Definition for a binary tree node.
 */
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

/**
 * [PROBLEM STATEMENT]
 * #1372 - Longest ZigZag Path in a Binary Tree (Medium)
 *
 * You are given the root of a binary tree.
 *
 * A ZigZag path for a binary tree is defined as follow:
 *
 * - Choose any node in the binary tree and a direction (right or left).
 *
 * - If the current direction is right, move to the right child of the current node; otherwise, move to the
 * left child.
 *
 * - Change the direction from right to left or from left to right.
 *
 * - Repeat the second and third steps until you can't move in the tree.
 *
 * Zigzag length is defined as the number of nodes visited - 1. (A single node has a length of 0).
 *
 * Return the longest ZigZag path contained in that tree.
 *
 * Example 1:
 *
 * Input: root = [1,null,1,1,1,null,null,1,1,null,1,null,null,null,1]
 * Output: 3
 * Explanation: Longest ZigZag path in blue nodes (right -> left -> right).
 *
 * Example 2:
 *
 * Input: root = [1,1,1,null,1,null,null,1,1,null,1]
 * Output: 4
 * Explanation: Longest ZigZag path in blue nodes (left -> right -> left -> right).
 *
 * Example 3:
 *
 * Input: root = [1]
 * Output: 0
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 5 * 10^4].
 *
 * - 1 <= Node.val <= 100
 */
public class Solution1372_LongestZigzagPathInABinaryTree_Approach2 {
    private int ans = 0;

    public int longestZigZag(TreeNode root) {
        dfs(root, true, 0);   // pretend start left
        dfs(root, false, 0);  // pretend start right
        return ans;
    }

    private void dfs(TreeNode node, boolean goLeft, int length) {
        if (node == null) return;

        // update max
        ans = Math.max(ans, length);

        if (goLeft) {
            // continue zigzag by going left (next turn will be right)
            dfs(node.left, false, length + 1);
            // restart fresh from right
            dfs(node.right, true, 1);
        } else {
            dfs(node.right, true, length + 1);
            dfs(node.left, false, 1);
        }
    }
}
