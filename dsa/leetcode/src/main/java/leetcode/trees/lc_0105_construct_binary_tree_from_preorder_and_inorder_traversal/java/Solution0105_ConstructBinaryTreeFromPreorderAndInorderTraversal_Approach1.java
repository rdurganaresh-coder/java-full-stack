package leetcode.trees.lc_0105_construct_binary_tree_from_preorder_and_inorder_traversal.java;

// Problem: Construct Binary Tree from Preorder and Inorder Traversal
// Approach 1/3: 【Video】2 solutions with O(n^2) and O(n) time
// Source: https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/

import java.util.*;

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
public class Solution0105_ConstructBinaryTreeFromPreorderAndInorderTraversal_Approach1 {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Deque<Integer> preorderQueue = new ArrayDeque<>();
        for (int val : preorder) {
            preorderQueue.offer(val);
        }

        return build(preorderQueue, inorder);        
    }

    private TreeNode build(Deque<Integer> preorder, int[] inorder) {
        if (inorder.length > 0) {
            int idx = indexOf(inorder, preorder.poll());
            TreeNode root = new TreeNode(inorder[idx]);

            root.left = build(preorder, Arrays.copyOfRange(inorder, 0, idx));
            root.right = build(preorder, Arrays.copyOfRange(inorder, idx + 1, inorder.length));

            return root;
        }
        return null;
    }

    private int indexOf(int[] arr, int value) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == value) {
                return i;
            }
        }
        return -1; // shouldn't happen with valid input
    }    
}
