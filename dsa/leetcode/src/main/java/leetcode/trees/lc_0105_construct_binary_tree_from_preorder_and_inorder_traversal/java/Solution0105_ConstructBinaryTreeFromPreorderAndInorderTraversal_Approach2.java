package leetcode.trees.lc_0105_construct_binary_tree_from_preorder_and_inorder_traversal.java;

// Problem: Construct Binary Tree from Preorder and Inorder Traversal
// Approach 2/3: [Beats 95.89%🔥] | Beginner Friendly Solution🚀| Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/

import java.util.*;

// Java implementation
/**
 * [PROBLEM STATEMENT]
 * #105 - Construct Binary Tree from Preorder and Inorder Traversal (Medium)
 *
 * Given two integer arrays preorder and inorder where preorder is the preorder traversal of a binary tree
 * and inorder is the inorder traversal of the same tree, construct and return the binary tree.
 *
 * Example 1:
 *
 * Input: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
 * Output: [3,9,20,null,null,15,7]
 *
 * Example 2:
 *
 * Input: preorder = [-1], inorder = [-1]
 * Output: [-1]
 *
 * Constraints:
 *
 * - 1 <= preorder.length <= 3000
 *
 * - inorder.length == preorder.length
 *
 * - -3000 <= preorder[i], inorder[i] <= 3000
 *
 * - preorder and inorder consist of unique values.
 *
 * - Each value of inorder also appears in preorder.
 *
 * - preorder is guaranteed to be the preorder traversal of the tree.
 *
 * - inorder is guaranteed to be the inorder traversal of the tree.
 */
public class Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach2 {
    int index = 0; // tracks position in preorder

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i); // map inorder value to its index
        }
        return helper(preorder, 0, inorder.length - 1, map);
    }

    private TreeNode helper(int[] preorder, int start, int end, HashMap<Integer, Integer> map) {
        if (start > end) return null;

        int rootVal = preorder[index++];
        TreeNode node = new TreeNode(rootVal);

        int inorderIndex = map.get(rootVal);

        node.left = helper(preorder, start, inorderIndex - 1, map);
        node.right = helper(preorder, inorderIndex + 1, end, map);

        return node;
    }
}
