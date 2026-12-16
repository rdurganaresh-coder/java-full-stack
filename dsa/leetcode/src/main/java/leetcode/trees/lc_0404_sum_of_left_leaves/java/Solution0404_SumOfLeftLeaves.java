package leetcode.trees.lc_0404_sum_of_left_leaves.java;

// Problem: Sum of Left Leaves
// Approach 1/1: 100% Beats || Easy & Simple JAVA Solution
// Source: https://leetcode.com/problems/sum-of-left-leaves/

import java.util.*;

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
/**
 * [PROBLEM STATEMENT]
 * #404 - Sum of Left Leaves (Easy)
 *
 * Given the root of a binary tree, return the sum of all left leaves.
 *
 * A leaf is a node with no children. A left leaf is a leaf that is the left child of another node.
 *
 * Example 1:
 *
 * Input: root = [3,9,20,null,null,15,7]
 * Output: 24
 * Explanation: There are two left leaves in the binary tree, with values 9 and 15 respectively.
 *
 * Example 2:
 *
 * Input: root = [1]
 * Output: 0
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 1000].
 *
 * - -1000 <= Node.val <= 1000
 */
public class Solution0404_SumOfLeftLeaves {
    public int sumOfLeftLeaves(TreeNode root) {
        return helper(root,false);

    }
    
    public int helper(TreeNode root, boolean isleft){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            return isleft ? root.val : 0;
        }
        
        

        int a = helper(root.left,true);
        int b = helper(root.right,false);

        return a+b;
    }
}
