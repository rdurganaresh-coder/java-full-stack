package leetcode.trees.lc_0102_binary_tree_level_order_traversal.java;

// Problem: Binary Tree Level Order Traversal
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/binary-tree-level-order-traversal/

import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
/**
 * [PROBLEM STATEMENT]
 * #102 - Binary Tree Level Order Traversal (Medium)
 *
 * Given the root of a binary tree, return the level order traversal of its nodes' values. (i.e., from left
 * to right, level by level).
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: [[3],[9,20],[15,7]]
 *
 * Example 2:
 *
 * Input: root = [1]
 * Output: [[1]]
 *
 * Example 3:
 *
 * Input: root = []
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 2000].
 *
 * - -1000 <= Node.val <= 1000
 */
public class Solution0102_BinaryTreeLevelOrderTraversal_Approach2 {

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();

        if (root == null) return res;

        queue.add(root);
        while (!queue.isEmpty()) {
            int len = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < len; i++) {
                TreeNode curr = queue.poll();
                level.add(curr.val);
                if (curr.left != null) {
                    queue.add(curr.left);
                }
                if (curr.right != null) {
                    queue.add(curr.right);
                }
            }
            res.add(level);
        }
        return res;
    }
}
