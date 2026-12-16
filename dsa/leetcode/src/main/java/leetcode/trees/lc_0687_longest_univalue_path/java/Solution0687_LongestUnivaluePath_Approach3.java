package leetcode.trees.lc_0687_longest_univalue_path.java;

// Problem: Longest Univalue Path
// Approach 3/3: Unique Approach Beats 100% | Brute Force && DFS | [Cpp/Java/Python]
// Source: https://leetcode.com/problems/longest-univalue-path/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #687 - Longest Univalue Path (Medium)
 *
 * Given the root of a binary tree, return the length of the longest path, where each node in the path has
 * the same value. This path may or may not pass through the root.
 *
 * The length of the path between two nodes is represented by the number of edges between them.
 *
 * Example 1:
 *
 * Input: root = [5,4,5,1,1,null,5]
 * Output: 2
 * Explanation: The shown image shows that the longest path of the same value (i.e. 5).
 *
 * Example 2:
 *
 * Input: root = [1,4,5,4,4,null,5]
 * Output: 2
 * Explanation: The shown image shows that the longest path of the same value (i.e. 4).
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 10^4].
 *
 * - -1000 <= Node.val <= 1000
 *
 * - The depth of the tree will not exceed 1000.
 */
public class Solution0687_LongestUnivaluePath_Approach3 {
    int maxi = 0;

    private int pathLen(TreeNode root, int val) {
        if (root == null || root.val != val) return 0;

        return 1 + Math.max(
            pathLen(root.left, val),
            pathLen(root.right, val)
        );
    }

    private void dfs(TreeNode root) {
        if (root == null) return;

        int left = pathLen(root.left, root.val);
        int right = pathLen(root.right, root.val);

        maxi = Math.max(maxi, left + right);

        dfs(root.left);
        dfs(root.right);
    }

    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return maxi;
    }
}
