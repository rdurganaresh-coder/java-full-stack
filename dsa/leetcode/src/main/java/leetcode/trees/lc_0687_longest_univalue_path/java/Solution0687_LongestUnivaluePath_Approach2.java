package leetcode.trees.lc_0687_longest_univalue_path.java;

// Problem: Longest Univalue Path
// Approach 2/3: [Beats 95.43% 🔥] | Beginner Friendly Solution 🚀 | Java, Python, C++, JavaScript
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
public class Solution0687_LongestUnivaluePath_Approach2 {
    int max = 0;
    public int longestUnivaluePath(TreeNode root) {
        maxPath(root);
        return max > 0 ? max - 1 : 0;
    }

    int maxPath(TreeNode node) {
        if (node == null) return 0;

        int left = maxPath(node.left);
        int right = maxPath(node.right);

        int leftArrow = 0, rightArrow = 0;

        if (node.left != null && node.left.val == node.val) {
            leftArrow = left;
        }
        if (node.right != null && node.right.val == node.val) {
            rightArrow = right;
        }

        max = Math.max(max, leftArrow + rightArrow + 1);
        return Math.max(leftArrow, rightArrow) + 1;
    }
}
