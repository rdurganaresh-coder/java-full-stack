package leetcode.trees.lc_0513_find_bottom_left_tree_value.java;

// Problem: Find Bottom Left Tree Value
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-bottom-left-tree-value/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #513 - Find Bottom Left Tree Value (Medium)
 *
 * You are given the root of a binary tree.
 *
 * Return the leftmost value in the last row of the tree.
 *
 * Example 1:
 *
 * Input: root = [2,1,3]
 * Output: 1
 * Explanation: The last row is [1,3], so the leftmost value is 1.
 *
 * Example 2:
 *
 * Input: root = [1,2,3,4,null,5,6,null,null,7]
 * Output: 7
 * Explanation: The last row contains only the node 7.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 10^4].
 *
 * - -2^31 <= Node.val <= 2^31 - 1
 */
public class Solution0513_FindBottomLeftTreeValue_Approach2 {
    public int findBottomLeftValue(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        TreeNode current = root;
        queue.add(current);

        while (!queue.isEmpty()) {
            current = queue.poll();
            if (current.right != null) {
                queue.add(current.right);
            }
            if (current.left != null) {
                queue.add(current.left);
            }
        }
        return current.val;
    }
}
