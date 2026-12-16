package leetcode.trees.lc_0101_symmetric_tree.java;

// Problem: Symmetric Tree
// Approach 1/2: 【Video】Going to left side and right side at the same time
// Source: https://leetcode.com/problems/symmetric-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #101 - Symmetric Tree (Easy)
 *
 * Given the root of a binary tree, check whether it is a mirror of itself (i.e., symmetric around its center).
 *
 * Example 1:
 *
 * Input: root = [1,2,2,3,4,4,3]
 * Output: true
 *
 * Example 2:
 *
 * Input: root = [1,2,2,null,3,null,3]
 * Output: false
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 1000].
 *
 * - -100 <= Node.val <= 100
 *
 * Follow up: Could you solve it both recursively and iteratively?
 */
public class Solution0101_SymmetricTree_Approach1 {
    public boolean isSymmetric(TreeNode root) {
        return isMirror(root.left, root.right);
    }
    
    private boolean isMirror(TreeNode n1, TreeNode n2) {
        if (n1 == null && n2 == null) {
            return true;
        }
        
        if (n1 == null || n2 == null) {
            return false;
        }
        
        return n1.val == n2.val && isMirror(n1.left, n2.right) && isMirror(n1.right, n2.left);
    }
}
