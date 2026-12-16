package leetcode.trees.lc_0971_flip_binary_tree_to_match_preorder_traversal.java;

// Problem: Flip Binary Tree To Match Preorder Traversal
// Approach 2/2: Easy code in java using DFS
// Source: https://leetcode.com/problems/flip-binary-tree-to-match-preorder-traversal/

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
 * #971 - Flip Binary Tree To Match Preorder Traversal (Medium)
 *
 * You are given the root of a binary tree with n nodes, where each node is uniquely assigned a value from 1
 * to n. You are also given a sequence of n values voyage, which is the desired pre-order traversal of the
 * binary tree.
 *
 * Any node in the binary tree can be flipped by swapping its left and right subtrees. For example, flipping
 * node 1 will have the following effect:
 *
 * Flip the smallest number of nodes so that the pre-order traversal of the tree matches voyage.
 *
 * Return a list of the values of all flipped nodes. You may return the answer in any order. If it is
 * impossible to flip the nodes in the tree to make the pre-order traversal match voyage, return the list
 * [-1].
 *
 * Example 1:
 *
 * Input: root = [1,2], voyage = [2,1]
 * Output: [-1]
 * Explanation: It is impossible to flip the nodes such that the pre-order traversal matches voyage.
 *
 * Example 2:
 *
 * Input: root = [1,2,3], voyage = [1,3,2]
 * Output: [1]
 * Explanation: Flipping node 1 swaps nodes 2 and 3, so the pre-order traversal matches voyage.
 *
 * Example 3:
 *
 * Input: root = [1,2,3], voyage = [1,2,3]
 * Output: []
 * Explanation: The tree's pre-order traversal already matches voyage, so no nodes need to be flipped.
 *
 * Constraints:
 *
 * - The number of nodes in the tree is n.
 *
 * - n == voyage.length
 *
 * - 1 <= n <= 100
 *
 * - 1 <= Node.val, voyage[i] <= n
 *
 * - All the values in the tree are unique.
 *
 * - All the values in voyage are unique.
 */
public class Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2 {
    List<Integer> ans = new ArrayList<>();
    int i = 0;
    public List<Integer> flipMatchVoyage(TreeNode root, int[] voyage) {
        dfs(root, voyage);
        return ans;
    }
    private void dfs(TreeNode root, int[] v){
        if(root == null || (ans.size() > 0 && ans.get(ans.size()-1) == -1)){
            return;
        }
        if(root.val != v[i++]){
            ans = new ArrayList<>();
            ans.add(-1);
        }
        else if(root.left != null && root.left.val != v[i]){
            ans.add(root.val);
            dfs(root.right, v);
            dfs(root.left, v);
        }
        else{
            dfs(root.left, v);
            dfs(root.right, v);
        }
    }
}
