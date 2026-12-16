package leetcode.trees.lc_1038_binary_search_tree_to_greater_sum_tree.java;

// Problem: Binary Search Tree to Greater Sum Tree
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/binary-search-tree-to-greater-sum-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1038 - Binary Search Tree to Greater Sum Tree (Medium)
 *
 * Given the root of a Binary Search Tree (BST), convert it to a Greater Tree such that every key of the
 * original BST is changed to the original key plus the sum of all keys greater than the original key in
 * BST.
 *
 * As a reminder, a binary search tree is a tree that satisfies these constraints:
 *
 * - The left subtree of a node contains only nodes with keys less than the node's key.
 *
 * - The right subtree of a node contains only nodes with keys greater than the node's key.
 *
 * - Both the left and right subtrees must also be binary search trees.
 *
 * Example 1:
 *
 * Input: root = [4,1,6,0,2,5,7,null,null,null,3,null,null,null,8]
 * Output: [30,36,21,36,35,26,15,null,null,null,33,null,null,null,8]
 *
 * Example 2:
 *
 * Input: root = [0,null,1]
 * Output: [1,null,1]
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [1, 100].
 *
 * - 0 <= Node.val <= 100
 *
 * - All the values in the tree are unique.
 *
 * Note: This question is the same as 538: https://leetcode.com/problems/convert-bst-to-greater-tree/
 */
public class Solution1038_BinarySearchTreeToGreaterSumTree_Approach1 {

    public TreeNode bstToGst(TreeNode root) {
        // Store the inorder traversal in an array.
        List<Integer> inorderTraversal = new ArrayList<>();
        inorder(root, inorderTraversal);

        // Reverse the array to get descending order.
        Collections.reverse(inorderTraversal);

        // Modify the values in the tree.
        replaceValues(root, inorderTraversal);
        return root;
    }

    // Perform any traversal of your choice to store node values.
    private void inorder(TreeNode root, List<Integer> inorderTraversal) {
        if (root == null) {
            return;
        }
        inorder(root.left, inorderTraversal);
        inorderTraversal.add(root.val);
        inorder(root.right, inorderTraversal);
    }

    // Function to modify the values in the tree.
    private void replaceValues(TreeNode root, List<Integer> inorderTraversal) {
        if (root == null) {
            return;
        }
        replaceValues(root.left, inorderTraversal);
        replaceValues(root.right, inorderTraversal);

        int nodeSum = 0;
        // Replace node with values greater than the current value.
        for (int i : inorderTraversal) {
            if (i > root.val) {
                nodeSum += i;
            } else {
                break;
            }
        }

        root.val += nodeSum;
    }
}
