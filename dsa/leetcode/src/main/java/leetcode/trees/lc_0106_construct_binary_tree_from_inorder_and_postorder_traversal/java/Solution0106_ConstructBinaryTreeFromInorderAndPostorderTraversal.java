package leetcode.trees.lc_0106_construct_binary_tree_from_inorder_and_postorder_traversal.java;

// Problem: Construct Binary Tree from Inorder and Postorder Traversal
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #106 - Construct Binary Tree from Inorder and Postorder Traversal (Medium)
 *
 * Given two integer arrays inorder and postorder where inorder is the inorder traversal of a binary tree
 * and postorder is the postorder traversal of the same tree, construct and return the binary tree.
 *
 * Example 1:
 *
 * Input: inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
 * Output: [3,9,20,null,null,15,7]
 *
 * Example 2:
 *
 * Input: inorder = [-1], postorder = [-1]
 * Output: [-1]
 *
 * Constraints:
 *
 * - 1 <= inorder.length <= 3000
 *
 * - postorder.length == inorder.length
 *
 * - -3000 <= inorder[i], postorder[i] <= 3000
 *
 * - inorder and postorder consist of unique values.
 *
 * - Each value of postorder also appears in inorder.
 *
 * - inorder is guaranteed to be the inorder traversal of the tree.
 *
 * - postorder is guaranteed to be the postorder traversal of the tree.
 */
public class Solution0106_ConstructBinaryTreeFromInorderAndPostorderTraversal {

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        HashMap<Integer, Integer> inMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inMap.put(inorder[i], i);
        }
        return helper(
            inorder,
            0,
            inorder.length - 1,
            postorder,
            0,
            postorder.length - 1,
            inMap
        );
    }

    public TreeNode helper(
        int[] inorder,
        int iStart,
        int iEnd,
        int[] postorder,
        int pStart,
        int pEnd,
        HashMap<Integer, Integer> inMap
    ) {
        if (pStart > pEnd || iStart > iEnd) {
            return null;
        }
        TreeNode root = new TreeNode(postorder[pEnd]);
        int index = inMap.get(postorder[pEnd]);
        int numsLeft = index - iStart;
        root.left =
            helper(
                inorder,
                iStart,
                index - 1,
                postorder,
                pStart,
                pStart + numsLeft - 1,
                inMap
            );
        root.right =
            helper(
                inorder,
                index + 1,
                iEnd,
                postorder,
                pStart + numsLeft,
                pEnd - 1,
                inMap
            );
        return root;
    }
}
