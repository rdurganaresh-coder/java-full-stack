package leetcode.trees.lc_0437_path_sum_iii.java;

// Problem: Path Sum III
// Approach 3/3: 🔥BEATS 💯 % 🎯 | 2 APPROACH |EASY & TRICKY👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
// Source: https://leetcode.com/problems/path-sum-iii/

import java.util.*;

import java.util.HashMap;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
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
public class Solution0437_PathSumIii_Approach3 {
    public int pathSum(TreeNode root, int targetSum) {
        HashMap<Integer, Integer> prefixSumCount = new HashMap<>();
        prefixSumCount.put(0, 1); // To handle cases where entire path matches targetSum
        return dfs(root, 0, targetSum, prefixSumCount);
    }

    private int dfs(TreeNode node, int currentSum, int targetSum, HashMap<Integer, Integer> prefixSumCount) {
        if (node == null) return 0;
        
        currentSum += node.val;
        int count = prefixSumCount.getOrDefault(currentSum - targetSum, 0);
        
        prefixSumCount.put(currentSum, prefixSumCount.getOrDefault(currentSum, 0) + 1);
        
        count += dfs(node.left, currentSum, targetSum, prefixSumCount);
        count += dfs(node.right, currentSum, targetSum, prefixSumCount);
        
        prefixSumCount.put(currentSum, prefixSumCount.get(currentSum) - 1);
        if (prefixSumCount.get(currentSum) == 0) {
            prefixSumCount.remove(currentSum);
        }
        
        return count;
    }
}
