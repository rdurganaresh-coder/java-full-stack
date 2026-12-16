package leetcode.trees.lc_0938_range_sum_of_bst.java;

// Problem: Range Sum of BST
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/range-sum-of-bst/

import java.util.*;

/*--------------------------
  Time Complexity: O(n)
  Space Complexity: O(n)
---------------------------*/  
/**
 * [PROBLEM STATEMENT]
 * #938 - Range Sum of BST (Easy)
 *
 * Given the root node of a binary search tree and two integers low and high, return the sum of values of
 * all nodes with a value in the inclusive range [low, high].
 *
 * Example 1:
 *
 * Input: root = [10,5,15,3,7,null,18], low = 7, high = 15
 * Output: 32
 * Explanation: Nodes 7, 10, and 15 are in the range [7, 15]. 7 + 10 + 15 = 32.
 *
 * Example 2:
 *
 * Input: root = [10,5,15,3,7,13,18,1,null,6], low = 6, high = 10
 * Output: 23
 * Explanation: Nodes 6, 7, and 10 are in the range [6, 10]. 6 + 7 + 10 = 23.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 2 * 10^4].
 *
 * - 1 <= Node.val <= 10^5
 *
 * - 1 <= low <= high <= 10^5
 *
 * - All Node.val are unique.
 */
public class Solution0938_RangeSumOfBst {
    public int rangeSumBST(TreeNode root, int low, int high) {
        if(root == null)
            return 0;
        if(root.val > high)
            return rangeSumBST(root.left, low, high);
        if(root.val < low)
            return rangeSumBST(root.right, low, high);
        return root.val + rangeSumBST(root.left, low, high) + rangeSumBST(root.right, low, high);    
    }
}
