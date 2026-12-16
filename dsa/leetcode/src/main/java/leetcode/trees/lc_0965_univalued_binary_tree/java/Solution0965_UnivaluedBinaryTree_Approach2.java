package leetcode.trees.lc_0965_univalued_binary_tree.java;

// Problem: Univalued Binary Tree
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/univalued-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #965 - Univalued Binary Tree (Easy)
 *
 * A binary tree is uni-valued if every node in the tree has the same value.
 *
 * Given the root of a binary tree, return true if the given tree is uni-valued, or false otherwise.
 *
 * Example 1:
 *
 * Input: root = [1,1,1,1,1,null,1]
 * Output: true
 *
 * Example 2:
 *
 * Input: root = [2,2,2,5,2]
 * Output: false
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 100].
 *
 * - 0 <= Node.val < 100
 */
public class Solution0965_UnivaluedBinaryTree_Approach2 {
    public boolean isUnivalTree(TreeNode root) {
        boolean left_correct = (root.left == null ||
                (root.val == root.left.val && isUnivalTree(root.left)));
        boolean right_correct = (root.right == null ||
                (root.val == root.right.val && isUnivalTree(root.right)));
        return left_correct && right_correct;
    }
}
