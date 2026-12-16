package leetcode.trees.lc_0230_kth_smallest_element_in_a_bst.java;

// Problem: Kth Smallest Element in a BST
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/kth-smallest-element-in-a-bst/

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
 * #230 - Kth Smallest Element in a BST (Medium)
 *
 * Given the root of a binary search tree, and an integer k, return the k^th smallest value (1-indexed) of
 * all the values of the nodes in the tree.
 *
 * Example 1:
 *
 * Input: root = [3,1,4,null,2], k = 1
 * Output: 1
 *
 * Example 2:
 *
 * Input: root = [5,3,6,2,4,null,null,1], k = 3
 * Output: 3
 *
 * Constraints:
 *
 * - The number of nodes in the tree is n.
 *
 * - 1 <= k <= n <= 10^4
 *
 * - 0 <= Node.val <= 10^4
 *
 * Follow up: If the BST is modified often (i.e., we can do insert and delete operations) and you need to
 * find the kth smallest frequently, how would you optimize?
 */
public class Solution0230_KthSmallestElementInABst_Approach2 {

    public int kthSmallest(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        inorder(root, list);
        return list.get(k - 1);
    }

    private void inorder(TreeNode root, List<Integer> list) {
        if (root == null) return;

        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }
}
