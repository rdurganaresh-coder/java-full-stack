package leetcode.trees.lc_1022_sum_of_root_to_leaf_binary_numbers.java;

// Problem: Sum of Root To Leaf Binary Numbers
// Approach 1/2: 🔥Naruto Beats 100% | See It In Action | Video🔥
// Source: https://leetcode.com/problems/sum-of-root-to-leaf-binary-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1022 - Sum of Root To Leaf Binary Numbers (Easy)
 *
 * You are given the root of a binary tree where each node has a value 0 or 1. Each root-to-leaf path
 * represents a binary number starting with the most significant bit.
 *
 * - For example, if the path is 0 -> 1 -> 1 -> 0 -> 1, then this could represent 01101 in binary, which is 13.
 *
 * For all leaves in the tree, consider the numbers represented by the path from the root to that leaf.
 * Return the sum of these numbers.
 *
 * The test cases are generated so that the answer fits in a 32-bits integer.
 *
 * Example 1:
 *
 * Input: root = [1,0,1,0,1,0,1]
 * Output: 22
 * Explanation: (100) + (101) + (110) + (111) = 4 + 5 + 6 + 7 = 22
 *
 * Example 2:
 *
 * Input: root = [0]
 * Output: 0
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 1000].
 *
 * - Node.val is 0 or 1.
 */
public class Solution1022_SumOfRootToLeafBinaryNumbers_Approach1 {
    
    public int sumRootToLeaf(TreeNode root) {
        return dfs(root, 0);
    }
    
    private int dfs(TreeNode node, int current) {
        if (node == null) {
            return 0;
        }
        
        current = current * 2 + node.val;
        
        if (node.left == null && node.right == null) {
            return current;
        }
        
        return dfs(node.left, current) + dfs(node.right, current);
    }
}
