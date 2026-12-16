package leetcode.trees.lc_0103_binary_tree_zigzag_level_order_traversal.java;

// Problem: Binary Tree Zigzag Level Order Traversal
// Approach 1/2: [Beats 100%🔥] | Using BFS and Deque🌲| Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #103 - Binary Tree Zigzag Level Order Traversal (Medium)
 *
 * Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. (i.e.,
 * from left to right, then right to left for the next level and alternate between).
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: [[3],[20,9],[15,7]]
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
 * - -100 <= Node.val <= 100
 */
public class Solution0103_BinaryTreeZigzagLevelOrderTraversal_Approach1 {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;

        Deque<TreeNode> q = new LinkedList<>();
        q.addFirst(root);
        boolean reverse = false;

        while (!q.isEmpty()) {
            List<Integer> current = new ArrayList<>();
            int level = q.size();

            for (int i = 0; i < level; i++) {
                if (!reverse) {
                    TreeNode curr = q.pollFirst();
                    current.add(curr.val);
                    if (curr.left != null) q.addLast(curr.left);
                    if (curr.right != null) q.addLast(curr.right);
                } else {
                    TreeNode curr = q.pollLast();
                    current.add(curr.val);
                    if (curr.right != null) q.addFirst(curr.right);
                    if (curr.left != null) q.addFirst(curr.left);
                }
            }

            res.add(current);
            reverse = !reverse;
        }

        return res;
    }
}
