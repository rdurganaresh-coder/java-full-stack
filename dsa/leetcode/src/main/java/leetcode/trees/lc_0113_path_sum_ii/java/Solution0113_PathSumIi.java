package leetcode.trees.lc_0113_path_sum_ii.java;

// Problem: Path Sum II
// Approach 1/1: [Beats 99.82%🔥] | Very Easy using DFS🚀| Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/path-sum-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #113 - Path Sum II (Medium)
 *
 * Given the root of a binary tree and an integer targetSum, return all root-to-leaf paths where the sum of
 * the node values in the path equals targetSum. Each path should be returned as a list of the node values,
 * not node references.
 *
 * A root-to-leaf path is a path starting from the root and ending at any leaf node. A leaf is a node with
 * no children.
 *
 * Example 1:
 *
 * Input: root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
 * Output: [[5,4,11,2],[5,8,4,5]]
 * Explanation: There are two paths whose sum equals targetSum:
 * 5 + 4 + 11 + 2 = 22
 * 5 + 8 + 4 + 5 = 22
 *
 * Example 2:
 *
 * Input: root = [1,2,3], targetSum = 5
 * Output: []
 *
 * Example 3:
 *
 * Input: root = [1,2], targetSum = 0
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 5000].
 *
 * - -1000 <= Node.val <= 1000
 *
 * - -1000 <= targetSum <= 1000
 */
public class Solution0113_PathSumIi {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> output = new ArrayList<>();
        dfs(root, targetSum, 0, output, new ArrayList<>());
        return output;
    }

    private void dfs(TreeNode root, int targetSum, int curSum,
                     List<List<Integer>> output, List<Integer> currentPath) {
        if (root == null) return;

        // Add current node's value to sum and path
        curSum += root.val;
        currentPath.add(root.val);

        // If it's a leaf and path sum equals target, add path to result
        if (root.left == null && root.right == null && curSum == targetSum) {
            output.add(new ArrayList<>(currentPath));
        }

        // Recur for children
        dfs(root.left, targetSum, curSum, output, currentPath);
        dfs(root.right, targetSum, curSum, output, currentPath);

        // Backtrack: remove current node
        currentPath.remove(currentPath.size() - 1);
    }
}
