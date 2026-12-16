package leetcode.trees.lc_0889_construct_binary_tree_from_preorder_and_postorder_traversal.java;

// Problem: Construct Binary Tree from Preorder and Postorder Traversal
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-postorder-traversal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #889 - Construct Binary Tree from Preorder and Postorder Traversal (Medium)
 *
 * Given two integer arrays, preorder and postorder where preorder is the preorder traversal of a binary
 * tree of distinct values and postorder is the postorder traversal of the same tree, reconstruct and return
 * the binary tree.
 *
 * If there exist multiple answers, you can return any of them.
 *
 * Example 1:
 *
 * Input: preorder = [1,2,4,5,3,6,7], postorder = [4,5,2,6,7,3,1]
 * Output: [1,2,3,4,5,6,7]
 *
 * Example 2:
 *
 * Input: preorder = [1], postorder = [1]
 * Output: [1]
 *
 * Constraints:
 *
 * - 1 <= preorder.length <= 30
 *
 * - 1 <= preorder[i] <= preorder.length
 *
 * - All the values of preorder are unique.
 *
 * - postorder.length == preorder.length
 *
 * - 1 <= postorder[i] <= postorder.length
 *
 * - All the values of postorder are unique.
 *
 * - It is guaranteed that preorder and postorder are the preorder traversal and postorder traversal of the
 * same binary tree.
 */
public class Solution0889_ConstructBinaryTreeFromPreorderAndPostorderTraversal_Approach3 {

    private int preIndex = 0;
    private int postIndex = 0;

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        return constructTree(preorder, postorder);
    }

    // Helper function to recursively build the tree
    private TreeNode constructTree(int[] preorder, int[] postorder) {
        // Create a new node with the value at the current preorder index
        TreeNode root = new TreeNode(preorder[preIndex++]);

        // Recursively construct the left subtree if the root is not the last of
        // its subtree
        if (root.val != postorder[postIndex]) {
            root.left = constructTree(preorder, postorder);
        }

        // Recursively construct the right subtree if the root is still not the
        // last of its subtree
        if (root.val != postorder[postIndex]) {
            root.right = constructTree(preorder, postorder);
        }

        // Mark this node and its subtree as fully processed
        postIndex++;
        return root;
    }
}
