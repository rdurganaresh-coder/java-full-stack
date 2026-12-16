package leetcode.trees.lc_0107_binary_tree_level_order_traversal_ii.java;

// Problem: Binary Tree Level Order Traversal II
// Approach 1/2: [Beats 92%🔥] | Using BFS🌳⬇️ | Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/binary-tree-level-order-traversal-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #107 - Binary Tree Level Order Traversal II (Medium)
 *
 * Given the root of a binary tree, return the bottom-up level order traversal of its nodes' values. (i.e.,
 * from left to right, level by level from leaf to root).
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: [[15,7],[9,20],[3]]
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
public class Solution0107_BinaryTreeLevelOrderTraversalIi_Approach1 {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int level = queue.size();
            List<Integer> current = new ArrayList<>();

            for (int i = 0; i < level; i++) {
                TreeNode curr = queue.poll();
                current.add(curr.val);
                if (curr.left != null) queue.offer(curr.left);
                if (curr.right != null) queue.offer(curr.right);
            }

            res.add(0, current); // Insert at beginning
        }

        return res;
    }
}
