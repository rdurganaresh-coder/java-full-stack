package leetcode.trees.lc_0124_binary_tree_maximum_path_sum.java;

// Problem: Binary Tree Maximum Path Sum
// Approach 1/3: 【Video】Need to understand what path is exactly!
// Source: https://leetcode.com/problems/binary-tree-maximum-path-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #124 - Binary Tree Maximum Path Sum (Hard)
 *
 * A path in a binary tree is a sequence of nodes where each pair of adjacent nodes in the sequence has an
 * edge connecting them. A node can only appear in the sequence at most once. Note that the path does not
 * need to pass through the root.
 *
 * The path sum of a path is the sum of the node's values in the path.
 *
 * Given the root of a binary tree, return the maximum path sum of any non-empty path.
 *
 * Example 1:
 *
 * Input: root = [1,2,3]
 * Output: 6
 * Explanation: The optimal path is 2 -> 1 -> 3 with a path sum of 2 + 1 + 3 = 6.
 *
 * Example 2:
 *
 * Input: root = [-10,9,20,null,null,15,7]
 * Output: 42
 * Explanation: The optimal path is 15 -> 20 -> 7 with a path sum of 15 + 20 + 7 = 42.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 3 * 10^4].
 *
 * - -1000 <= Node.val <= 1000
 */
public class Solution0124_BinaryTreeMaximumPathSum_Approach1 {
    public int maxPathSum(TreeNode root) {
        int[] res = { root.val };
        dfs(root, res);
        return res[0];
    }

    private int dfs(TreeNode node, int[] res) {
        if (node == null) {
            return 0;
        }

        // Recursively compute the maximum sum of the left and right subtree paths.
        int leftSum = Math.max(0, dfs(node.left, res));
        int rightSum = Math.max(0, dfs(node.right, res));

        // Update the maximum path sum encountered so far (with split).
        res[0] = Math.max(res[0], leftSum + rightSum + node.val);

        // Return the maximum sum of the path (without split).
        return Math.max(leftSum, rightSum) + node.val;
    }    
}
