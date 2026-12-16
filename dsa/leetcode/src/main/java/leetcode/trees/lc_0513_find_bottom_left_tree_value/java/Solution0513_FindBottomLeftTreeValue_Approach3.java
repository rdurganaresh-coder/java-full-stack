package leetcode.trees.lc_0513_find_bottom_left_tree_value.java;

// Problem: Find Bottom Left Tree Value
// Approach 3/3: NeetCode Optimal Java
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
public class Solution0513_FindBottomLeftTreeValue_Approach3 {
    
    static class pair {
        TreeNode node;
        int level;
        pair(TreeNode node, int level) {
            this.node = node;
            this.level = level;
        }
    }
    
    public static int findBottomLeftValue(TreeNode root) {
        Queue<pair> q = new ArrayDeque<>();
        q.add(new pair(root, 0));
        pair ans = new pair(root, 0);
        while (!q.isEmpty()) {
            pair current = q.poll();
            TreeNode currentNode = current.node;
            int currentLevel = current.level;
            if (currentNode.left != null) q.add(new pair(currentNode.left, currentLevel + 1));
            if (currentNode.right != null) q.add(new pair(currentNode.right, currentLevel + 1));
            if (ans.level < currentLevel) ans = current;
        }
        return ans.node.val;
    }
}
