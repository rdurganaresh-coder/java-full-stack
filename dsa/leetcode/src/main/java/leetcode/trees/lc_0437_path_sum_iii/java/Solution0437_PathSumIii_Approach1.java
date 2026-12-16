package leetcode.trees.lc_0437_path_sum_iii.java;

// Problem: Path Sum III
// Approach 1/3: Prefix Sum + HashMap Complete Guide | O(n) | C++ ✔️
// Source: https://leetcode.com/problems/path-sum-iii/

import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int x) { val = x; }
}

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
public class Solution0437_PathSumIii_Approach1 {
    public int pathSum(TreeNode root, int targetSum) {
        Map<Long, Integer> prefix = new HashMap<>();
        prefix.put(0L, 1); // base
        return dfs(root, 0L, targetSum, prefix);
    }

    private int dfs(TreeNode node, long currSum, int target,
                    Map<Long, Integer> prefix) {
        if (node == null) return 0;
        currSum += node.val;
        int count = prefix.getOrDefault(currSum - target, 0);
        prefix.put(currSum, prefix.getOrDefault(currSum, 0) + 1);
        count += dfs(node.left, currSum, target, prefix);
        count += dfs(node.right, currSum, target, prefix);
        prefix.put(currSum, prefix.get(currSum) - 1); // backtrack
        return count;
    }
}
