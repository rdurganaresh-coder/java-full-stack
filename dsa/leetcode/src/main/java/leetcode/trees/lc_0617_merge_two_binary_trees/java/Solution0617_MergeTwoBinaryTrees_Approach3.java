package leetcode.trees.lc_0617_merge_two_binary_trees.java;

// Problem: Merge Two Binary Trees
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/merge-two-binary-trees/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #617 - Merge Two Binary Trees (Easy)
 *
 * You are given two binary trees root1 and root2.
 *
 * Imagine that when you put one of them to cover the other, some nodes of the two trees are overlapped
 * while the others are not. You need to merge the two trees into a new binary tree. The merge rule is that
 * if two nodes overlap, then sum node values up as the new value of the merged node. Otherwise, the NOT
 * null node will be used as the node of the new tree.
 *
 * Return the merged tree.
 *
 * Note: The merging process must start from the root nodes of both trees.
 *
 * Example 1:
 *
 * Input: root1 = [1,3,2,5], root2 = [2,1,3,null,4,null,7]
 * Output: [3,4,5,5,4,null,7]
 *
 * Example 2:
 *
 * Input: root1 = [1], root2 = [1,2]
 * Output: [2,2]
 *
 * Constraints:
 *
 * - The number of nodes in both trees is in the range [0, 2000].
 *
 * - -10^4 <= Node.val <= 10^4
 */
public class Solution0617_MergeTwoBinaryTrees_Approach3 {

    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null && root2 == null) return null;

        int val1 = root1 != null ? root1.val : 0;
        int val2 = root2 != null ? root2.val : 0;

        TreeNode root = new TreeNode(val1 + val2);

        // merge left side of trees if they are not null
        root.left =
            mergeTrees(
                (root1 != null && root1.left != null) ? root1.left : null,
                (root2 != null && root2.left != null) ? root2.left : null
            );

        // merge righ side of trees if they are not null
        root.right =
            mergeTrees(
                (root1 != null && root1.right != null) ? root1.right : null,
                (root2 != null && root2.right != null) ? root2.right : null
            );

        return root;
    }
}
