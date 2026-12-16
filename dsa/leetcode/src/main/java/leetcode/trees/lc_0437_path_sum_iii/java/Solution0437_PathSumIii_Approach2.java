package leetcode.trees.lc_0437_path_sum_iii.java;

// Problem: Path Sum III
// Approach 2/3: 🌳 From DFS at Every Node to Optimal Prefix Sum on Trees | Beats 100% | O(N²) → O(N) | C++
// Source: https://leetcode.com/problems/path-sum-iii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #437 - Path Sum III (Medium)
 *
 * Given the root of a binary tree and an integer targetSum, return the number of paths where the sum of the
 * values along the path equals targetSum.
 *
 * The path does not need to start or end at the root or a leaf, but it must go downwards (i.e., traveling
 * only from parent nodes to child nodes).
 *
 * Example 1:
 *
 * Input: root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
 * Output: 3
 * Explanation: The paths that sum to 8 are shown.
 *
 * Example 2:
 *
 * Input: root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
 * Output: 3
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 1000].
 *
 * - -10^9 <= Node.val <= 10^9
 *
 * - -1000 <= targetSum <= 1000
 */
public class Solution0437_PathSumIii_Approach2 {

    int ans = 0;

    // Counts all valid paths starting from the current node.
    private void dfs(TreeNode root, long sum, int target) {

        if (root == null)
            return;

        sum += root.val;

        if (sum == target)
            ans++;

        dfs(root.left, sum, target);
        dfs(root.right, sum, target);
    }

    public int pathSum(TreeNode root, int targetSum) {

        if (root == null)
            return 0;

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {

            TreeNode node = stack.pop();

            dfs(node, 0, targetSum);

            if (node.left != null)
                stack.push(node.left);

            if (node.right != null)
                stack.push(node.right);
        }

        return ans;
    }
}
