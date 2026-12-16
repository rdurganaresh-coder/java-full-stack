package leetcode.trees.lc_0894_all_possible_full_binary_trees.java;

// Problem: All Possible Full Binary Trees
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/all-possible-full-binary-trees/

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
 * #894 - All Possible Full Binary Trees (Medium)
 *
 * Given an integer n, return a list of all possible full binary trees with n nodes. Each node of each tree
 * in the answer must have Node.val == 0.
 *
 * Each element of the answer is the root node of one possible tree. You may return the final list of trees
 * in any order.
 *
 * A full binary tree is a binary tree where each node has exactly 0 or 2 children.
 *
 * Example 1:
 *
 * Input: n = 7
 * Output: [[0,0,0,null,null,0,0,null,null,0,0],[0,0,0,null,null,0,0,0,0],[0,0,0,0,0,0,0],[0,0,0,0,0,null,nu
 * ll,null,null,0,0],[0,0,0,0,0,null,null,0,0]]
 *
 * Example 2:
 *
 * Input: n = 3
 * Output: [[0,0,0]]
 *
 * Constraints:
 *
 * - 1 <= n <= 20
 */
public class Solution0894_AllPossibleFullBinaryTrees_Approach2 {
    public List<TreeNode> allPossibleFBT(int n) {
        if (n % 2 == 0) {
            return new ArrayList<>();
        }

        List<List<TreeNode>> dp = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            dp.add(new ArrayList<>());
        }
        
        dp.get(1).add(new TreeNode(0));
        for (int count = 3; count <= n; count += 2) {
            for (int i = 1; i < count - 1; i += 2) {
                int j = count - 1 - i;
                for (TreeNode left : dp.get(i)) {
                    for (TreeNode right : dp.get(j)) {
                        TreeNode root = new TreeNode(0, left, right);
                        dp.get(count).add(root);
                    }
                }
            }
        }
        
        return dp.get(n);
    }
}
